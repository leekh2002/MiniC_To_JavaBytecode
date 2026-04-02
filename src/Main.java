import generated.MiniCLexer;
import generated.MiniCParser;
import generated.*;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws Exception {
        MiniCLexer lexer = new MiniCLexer(CharStreams.fromFileName("input.mc"));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        MiniCParser parser = new MiniCParser(tokens);
        ParseTree tree = parser.program();

        ParseTreeWalker walker = new ParseTreeWalker();
        TypeChecker typeChecker = new TypeChecker();
        walker.walk(typeChecker, tree);
        MiniC2IR printer =  new MiniC2IR();
        walker.walk(printer, tree);

        Files.write(
                Paths.get("./output.ir"),
                printer.sb.toString().getBytes(StandardCharsets.UTF_8)
        );

        IRLexer lex = new IRLexer(CharStreams.fromFileName("output.ir"));
        CommonTokenStream token = new CommonTokenStream(lex);
        IRParser par = new IRParser(token);
        ParseTree t = par.program();

        ParseTreeWalker w = new ParseTreeWalker();
        IR2Jasmin irprinter = new IR2Jasmin();
        w.walk(irprinter, t);

        Files.write(
                Paths.get("./output.j"),
                irprinter.sb.toString().getBytes(StandardCharsets.UTF_8)
        );

        ThreeAddrCFG cfg = new ThreeAddrCFG("output.ir");
        String dot = cfg.getDot();

        Files.write(
                Paths.get("./cfg.dot"),
                dot.getBytes(StandardCharsets.UTF_8)
        );

    }
}


