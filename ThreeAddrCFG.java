import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class ThreeAddrCFG {
    static class BasicBlock {
        String funcName;
        int index;
        List<String> lines = new ArrayList<>();
        String label = null;

        BasicBlock(String funcName, int index) {
            this.funcName = funcName;
            this.index = index;
        }

        String getId() {
            return funcName + "_B" + index;
        }
    }

    static class FunctionCFG {
        String name;
        List<BasicBlock> blocks = new ArrayList<>();
        List<String[]> edges = new ArrayList<>();

        FunctionCFG(String name) {
            this.name = name;
        }
    }

    private final String dotGraph;


    public ThreeAddrCFG(String filepath) throws IOException {
        String source = Files.readString(Path.of(filepath));

        Map<String, List<String>> funcs = parseFunctions(source);
        List<FunctionCFG> cfgs = new ArrayList<>();

        for (String name : funcs.keySet()) {
            cfgs.add(buildCFG(name, funcs.get(name)));
        }

        this.dotGraph = buildDot(cfgs);
    }


    public String getDot() {
        return dotGraph;
    }

    private static String escapeDot(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }


    private static Map<String, List<String>> parseFunctions(String source) {
        Map<String, List<String>> result = new LinkedHashMap<>();
        List<String> lines = Arrays.asList(source.split("\n"));

        Pattern header = Pattern.compile("^\\s*function\\s+(\\w+)");
        Pattern end = Pattern.compile("^\\s*end\\s+function");

        String curName = null;
        List<String> curBody = null;

        for (String line : lines) {
            Matcher m = header.matcher(line);
            if (m.find()) {
                if (curName != null) result.put(curName, curBody);
                curName = m.group(1);
                curBody = new ArrayList<>();
                continue;
            }

            if (end.matcher(line).find()) {
                if (curName != null) result.put(curName, curBody);
                curName = null;
                curBody = null;
                continue;
            }

            if (curName != null && !line.trim().isEmpty()) {
                curBody.add(line.trim());
            }
        }

        return result;
    }

    private static List<BasicBlock> buildBasicBlocks(String func, List<String> body) {
        List<BasicBlock> blocks = new ArrayList<>();

        Pattern isLabel = Pattern.compile("^(\\w+):$");
        Pattern terminator = Pattern.compile("^(cjump\\b|jump\\b|return\\b)");

        BasicBlock cur = null;
        boolean prevTerm = false;

        for (String line : body) {
            boolean labelLine = isLabel.matcher(line).find();

            if (cur == null || labelLine || prevTerm) {
                cur = new BasicBlock(func, blocks.size());
                blocks.add(cur);
                prevTerm = false;
            }

            cur.lines.add(line);

            Matcher m = isLabel.matcher(line);
            if (m.find()) cur.label = m.group(1);

            if (terminator.matcher(line).find()) prevTerm = true;
        }

        return blocks;
    }

    private static FunctionCFG buildCFG(String funcName, List<String> body) {
        FunctionCFG cfg = new FunctionCFG(funcName);
        cfg.blocks = buildBasicBlocks(funcName, body);

        Map<String, String> labelToBlock = new HashMap<>();
        for (BasicBlock bb : cfg.blocks) {
            if (bb.label != null) labelToBlock.put(bb.label, bb.getId());
        }

        Pattern cjump = Pattern.compile("^cjump\\s+.*\\s+(\\w+)$");
        Pattern jump = Pattern.compile("^jump\\s+(\\w+)$");

        for (int i = 0; i < cfg.blocks.size(); i++) {
            BasicBlock bb = cfg.blocks.get(i);
            if (bb.lines.isEmpty()) continue;

            String last = bb.lines.get(bb.lines.size() - 1);

            Matcher mCJ = cjump.matcher(last);
            Matcher mJ = jump.matcher(last);

            boolean isReturn = last.startsWith("return");

            if (mCJ.find()) {
                String target = mCJ.group(1);
                if (labelToBlock.containsKey(target))
                    cfg.edges.add(new String[]{bb.getId(), labelToBlock.get(target)});

                if (i + 1 < cfg.blocks.size())
                    cfg.edges.add(new String[]{bb.getId(), cfg.blocks.get(i + 1).getId()});
            }
            else if (mJ.find()) {
                String target = mJ.group(1);
                if (labelToBlock.containsKey(target))
                    cfg.edges.add(new String[]{bb.getId(), labelToBlock.get(target)});
            }
            else if (!isReturn) {
                if (i + 1 < cfg.blocks.size())
                    cfg.edges.add(new String[]{bb.getId(), cfg.blocks.get(i + 1).getId()});
            }
        }

        return cfg;
    }

    private static String buildDot(List<FunctionCFG> cfgs) {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph CFG {\n");
        sb.append("  node [shape=box, fontname=\"Consolas\"];\n");

        for (FunctionCFG cfg : cfgs) {
            sb.append("  subgraph cluster_").append(cfg.name).append(" {\n");
            sb.append("    label=\"").append(cfg.name).append("\";\n");

            for (BasicBlock bb : cfg.blocks) {
                StringBuilder label = new StringBuilder();
                for (String ln : bb.lines) label.append(escapeDot(ln)).append("\\l");

                sb.append("    ").append(bb.getId())
                        .append(" [label=\"").append(label).append("\"];\n");
            }

            for (String[] e : cfg.edges) {
                sb.append("    ").append(e[0]).append(" -> ").append(e[1]).append(";\n");
            }

            sb.append("  }\n");
        }

        sb.append("}\n");
        return sb.toString();
    }
}
