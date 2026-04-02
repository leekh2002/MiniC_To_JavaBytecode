import generated.IRBaseListener;
import generated.IRParser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTreeProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class IR2Jasmin extends IRBaseListener {
    public StringBuilder sb = new StringBuilder();
    public ArrayList<String> localVars = new ArrayList<>();
    public ArrayList<String> arrayVars = new ArrayList<>();
    public int labelCount = 0;
    public Map<String, String> irToJasminLabels = new HashMap<>();
    public Map<String, String> funParamTypes = new HashMap<>();
    public Map<String, String> funReturnTypes = new HashMap<>();
    ParseTreeProperty<String> result = new ParseTreeProperty<>();

    @Override public void enterProgram(IRParser.ProgramContext ctx) {
        sb.append(".class public Main\n" +
                ".super java/lang/Object\n\n" +
                ".method public <init>()V\n" +
                "   aload_0\n" +
                "   invokenonvirtual java/lang/Object/<init>()V\n" +
                "   return\n" +
                ".end method\n\n"
                );
    }

    @Override public void exitProgram(IRParser.ProgramContext ctx) {
        for(IRParser.FunctionContext funcCtx : ctx.function()) {
            sb.append(result.get(funcCtx));
        }
    }

    @Override public void enterFunction(IRParser.FunctionContext ctx) {
        String paramTypes = "";
        String returnType = ctx.type_spec(ctx.type_spec().size() - 1).getText();
        String ident = ctx.IDENT(0).getText();

        if (returnType.contains("[")) {
            returnType = "[" + returnType.substring(0,1);
        }


        localVars.clear();
        if(ctx.IDENT(0).getText().equals("main")) {
            localVars.add("args");
        }

        for(int i = 0; i < ctx.type_spec().size() - 1; i++) {
            String type = ctx.type_spec(i).getText();
            String paramName = ctx.IDENT(i+1).getText();
            localVars.add(paramName);
            if(type.contains("[")) {
                type = "[" + type.substring(0,1);
                arrayVars.add(paramName);
            }
            paramTypes = paramTypes + type;
        }

        funParamTypes.put(ident, paramTypes);
        funReturnTypes.put(ident, returnType);

    }

    @Override public void exitFunction(IRParser.FunctionContext ctx) {
        String ident = ctx.IDENT(0).getText();
        String paramTypes = funParamTypes.get(ident);
        String returnType = funReturnTypes.get(ident);


        if(ident.equals("main")) {
            result.put(ctx, ".method public static main([Ljava/lang/String;)V\n" +
                    ".limit stack 32\n" +
                    ".limit locals 32\n" +
                    result.get(ctx.instructions()) +
                    "   return\n" +
                    ".end method\n\n");
        } else {

            result.put(ctx, ".method public static " + ident + "(" + paramTypes + ")" + returnType + "\n" +
                    ".limit stack 32\n" +
                    ".limit locals 32\n" +
                    result.get(ctx.instructions()) +
                    "   return\n" +
                    ".end method\n\n");
        }
    }

    @Override public void exitInstructions(IRParser.InstructionsContext ctx) {
        StringBuilder instrs = new StringBuilder();
        for(IRParser.InstructionContext instrCtx : ctx.instruction()) {
            instrs.append(result.get(instrCtx));
        }
        result.put(ctx, instrs.toString());
    }

    @Override public void exitInstruction(IRParser.InstructionContext ctx) {
        if(ctx.assign_instruction() != null) {
            result.put(ctx, result.get(ctx.assign_instruction()));
        } else if(ctx.label() != null) {
            result.put(ctx, result.get(ctx.label()));
        } else if(ctx.return_instruction() != null) {
            result.put(ctx, result.get(ctx.return_instruction()));
        } else if(ctx.call_instruction() != null) {
            result.put(ctx, result.get(ctx.call_instruction()));
        } else if(ctx.branch_instruction() != null) {
            result.put(ctx, result.get(ctx.branch_instruction()));
        } else {
            result.put(ctx, result.get(ctx.array_decl()));
        }
    }

    @Override public void exitLabel(IRParser.LabelContext ctx) {
        String labelName = ctx.IDENT().getText();
        if (!irToJasminLabels.containsKey(labelName)) {
            irToJasminLabels.put(labelName, "L" + labelCount);
            labelCount++;
        }
        labelName = irToJasminLabels.get(labelName);
        result.put(ctx, labelName + ":\n");
    }

    @Override public void exitArray_decl(IRParser.Array_declContext ctx) {
        String ident = ctx.IDENT().getText();
        String size = ctx.operand().getText();
        if(!localVars.contains(ident)) {
            localVars.add(ident);
        }
        int identIndex = localVars.indexOf(ident);
        String sizeLoadInstr = size.matches("-?\\d+") ? "   bipush " + size : "   iload " + localVars.indexOf(size);
        result.put(ctx,
                sizeLoadInstr + "\n" +
                        "   newarray int\n" +
                        "   astore " + identIndex + "\n");
        arrayVars.add(ident);
    }

    @Override public void exitAssign_instruction(IRParser.Assign_instructionContext ctx) {
        if (ctx.getChildCount() == 3) {
            String dest = ctx.IDENT(0).getText();
            String src = ctx.operand(0).getText();

            if(!localVars.contains(dest)) {
                localVars.add(dest);
            }
            if(!localVars.contains(src) && !src.matches("-?\\d+")) {
                localVars.add(src);
            }
            int destIndex = localVars.indexOf(dest);

            String loadInstr = src.matches("-?\\d+") ? "   bipush " + src : "   iload " + localVars.indexOf(src);
            result.put(ctx,
                    loadInstr + "\n" +
                    "   istore " + destIndex + "\n");
        } else if (ctx.getChild(0).getText().equals("[")) {
            // TODO: Handle array assignments
            String dest = ctx.IDENT(0).getText();
            String src = ctx.operand(0).getText();
            if(!localVars.contains(dest)) {
                localVars.add(dest);
            }
            if(!localVars.contains(src) && !src.matches("-?\\d+")) {
                localVars.add(src);
            }
            int destIndex = localVars.indexOf(dest);

            String loadInstr = src.matches("-?\\d+") ? "   bipush " + src : "   iload " + localVars.indexOf(src);

            result.put(ctx, "   iload " + destIndex + "\n" +
                    "   bipush 4\n" +
                    "   idiv\n" +
                    loadInstr + "\n" +
                    "   iastore\n");
        } else if (ctx.getChild(2).getText().equals("[")) {
            // TODO: Handle array assignments
            String dest = ctx.IDENT(0).getText();
            String src = ctx.IDENT(1).getText();
            if(!localVars.contains(dest)) {
                localVars.add(dest);
            }
            if(!localVars.contains(src)) {
                localVars.add(src);
            }
            int destIndex = localVars.indexOf(dest);
            result.put(ctx,
                    "   iload " + localVars.indexOf(src) + "\n" +
                    "   bipush 4\n" +
                    "   idiv\n" +
                    "   iaload\n" +
                    "   istore " + destIndex + "\n");
        } else if (ctx.getChild(2).getText().equals("addr")) {
            // TODO: Handle array assignments
            String dest = ctx.IDENT(0).getText();
            String src = ctx.IDENT(1).getText();
            if(!localVars.contains(dest)) {
                localVars.add(dest);
            }
            if(!localVars.contains(src)) {
                localVars.add(src);
            }
            int destIndex = localVars.indexOf(dest);
            result.put(ctx, "   aload " + localVars.indexOf(src) + "\n" +
                    "   bipush 0\n" +
                    "   istore " + destIndex + "\n");

        } else if (ctx.getChildCount() == 4) {
            String dest = ctx.IDENT(0).getText();
            String op = ctx.getChild(2).getText();
            String src = ctx.operand(0).getText();
            if(!localVars.contains(dest)) {
                localVars.add(dest);
            }
            if(!localVars.contains(src) && !src.matches("-?\\d+")) {
                localVars.add(src);
            }
            int destIndex = localVars.indexOf(dest);
            String src2 = src;
            String loadInstr = src.matches("-?\\d+") ? "   bipush " + src : "   iload " + localVars.indexOf(src);
            String operation = "";
            switch(op) {
                case "neg":
                    operation = "ineg";
                    break;
                case "not":
                    operation = "iconst_1\n   ixor";
                    break;
                case "pos":
                    operation = "";
                    break;
                case "dec":
                    operation = "bipush 1\n   isub";
                    break;
                case "inc":
                    operation = "bipush 1\n   iadd";
                    break;
            }
            result.put(ctx,
                    loadInstr + "\n" +
                    "   " + operation + "\n" +
                    "   istore " + destIndex + "\n");

        } else {
            String dest = ctx.IDENT(0).getText();
            String src1 = ctx.operand(0).getText();
            String op = ctx.getChild(3).getText();
            String src2 = ctx.operand(1).getText();
            boolean isComparison = op.equals("eq") ||
                    op.equals("neq") ||
                    op.equals("lt") ||
                    op.equals("leq") ||
                    op.equals("gt") ||
                    op.equals("geq");
            if(!localVars.contains(dest)) {
                localVars.add(dest);
            }
            if(!localVars.contains(src1) && !src1.matches("-?\\d+")) {
                localVars.add(src1);
            }
            if(!localVars.contains(src2) && !src2.matches("-?\\d+")) {
                localVars.add(src2);
            }
            int destIndex = localVars.indexOf(dest);
            String operation = "";

            String src1LoadInstr = src1.matches("-?\\d+") ? "   bipush " + src1 : "   iload " + localVars.indexOf(src1);
            String src2LoadInstr = src2.matches("-?\\d+") ? "   bipush " + src2 : "   iload " + localVars.indexOf(src2);
            switch(op) {
                case "add":
                    operation = "iadd";
                    break;
                case "sub":
                    operation = "isub";
                    break;
                case "mul":
                    operation = "imul";
                    break;
                case "div":
                    operation = "idiv";
                    break;
                case "mod":
                    operation = "irem";
                    break;
                case "and":
                    operation = "iand";
                    break;
                case "or":
                    operation = "ior";
                    break;
                case "eq":
                    operation = "if_icmpeq";
                    break;
                case "neq":
                    operation = "if_icmpne";
                    break;
                case "lt":
                    operation = "if_icmplt";
                    break;
                case "leq":
                    operation = "if_icmple";
                    break;
                case "gt":
                    operation = "if_icmpgt";
                    break;
                case "geq":
                    operation = "if_icmpge";
                    break;
            }
            if (isComparison) {
                result.put(ctx,
                        src1LoadInstr + "\n" +
                        src2LoadInstr + "\n" +
                        "   " + operation + " L" + labelCount + "\n" +
                        "   bipush 0\n" +
                        "   goto L" + (labelCount+1) + "\n" +
                        "L" + labelCount + ":\n" +
                        "   bipush 1\n" +
                        "L" + (labelCount+1) + ":\n" +
                        "   istore " + destIndex + "\n");
                labelCount += 2;

            } else {
                result.put(ctx,
                        src1LoadInstr + "\n" +
                        src2LoadInstr + "\n" +
                        "   " + operation + "\n" +
                        "   istore " + destIndex + "\n");
            }
        }
    }

    @Override public void exitBranch_instruction(IRParser.Branch_instructionContext ctx) {
        if(ctx.getChildCount() == 2) {
            String label = ctx.IDENT().getText();
            if (!irToJasminLabels.containsKey(label)) {
                irToJasminLabels.put(label, "L" + labelCount);
                labelCount++;
            }
            result.put(ctx,
                    "   goto " + irToJasminLabels.get(label) + "\n");
        } else {
            String condVar = ctx.operand().getText();
            String label = ctx.IDENT().getText();
            if (!irToJasminLabels.containsKey(label)) {
                irToJasminLabels.put(label, "L" + labelCount);
                labelCount++;
            }
            if(!localVars.contains(condVar)) {
                localVars.add(condVar);
            }
            int condIndex = localVars.indexOf(condVar);
            result.put(ctx,
                    "   iload " + condIndex + "\n" +
                    "   ifne " + irToJasminLabels.get(label) + "\n");
        }
    }

    @Override public void exitCall_instruction(IRParser.Call_instructionContext ctx) {
        String funcName = ctx.IDENT(1).getText();
        String ident = ctx.IDENT(0).getText();
        if(!localVars.contains(ident)) {
            localVars.add(ident);
        }
        int identIndex = localVars.indexOf(ident);
        StringBuilder argsLoad = new StringBuilder();
        for (int i = 0; i < ctx.operand().size(); i++) {
            String arg = ctx.operand(i).getText();
            if(!localVars.contains(arg) && !arg.matches("-?\\d+")) {
                localVars.add(arg);
            }
            String argLoadInstr = "   iload ";
            if(arrayVars.contains(arg)) {
                argLoadInstr = "   aload ";
            }
            String loadInstr = arg.matches("-?\\d+") ? "   bipush " + arg : argLoadInstr + localVars.indexOf(arg);
            argsLoad.append(loadInstr).append("\n");
        }
        if (funcName.equals("print")) {
            result.put(ctx,
                    "   getstatic java/lang/System/out Ljava/io/PrintStream;\n" +
                    argsLoad.toString() +
                    "   invokevirtual java/io/PrintStream/println(I)V\n");

        } else if (funcName.equals("scan")) {
            result.put(ctx,
                    "   new java/util/Scanner\n" +
                    "   dup\n" +
                    "   getstatic java/lang/System/in Ljava/io/InputStream;\n" +
                    "   invokespecial java/util/Scanner/<init>(Ljava/io/InputStream;)V\n" +
                    "   invokevirtual java/util/Scanner/nextInt()I\n" +
                    "   istore " + identIndex + "\n");
        } else {
            String storeInstr = "";
            if (!funReturnTypes.get(funcName).equals("V")) {
                storeInstr = "   istore " + identIndex + "\n";
            }
            result.put(ctx,
                    argsLoad.toString() +
                    "   invokestatic Main/" + funcName + "(" +
                    funParamTypes.get(funcName) + ")" + funReturnTypes.get(funcName) + "\n" +
                    storeInstr);
        }
    }

    @Override public void exitReturn_instruction(IRParser.Return_instructionContext ctx) {
        if (ctx.operand() != null) {
            String retVal = ctx.operand().getText();
            if(!localVars.contains(retVal) && !retVal.matches("-?\\d+")) {
                localVars.add(retVal);
            }

            String loadInstr = retVal.matches("-?\\d+") ? "   bipush " + retVal : "   iload " + localVars.indexOf(retVal);
            result.put(ctx,
                    loadInstr + "\n" +
                    "   ireturn\n");
        } else {
            result.put(ctx,
                    "   return\n");
        }
    }

    @Override public void enterType_spec(IRParser.Type_specContext ctx) {
        if (ctx.getText().equals("int[]")) {
            result.put(ctx, "[I");
        } else if (ctx.getText().equals("void[]")) {
            result.put(ctx, "[V");
        } else if (ctx.getText().equals("int")) {
            result.put(ctx, "I");
        } else {
            result.put(ctx, "V");
        }
    }

    @Override public void exitOperand(IRParser.OperandContext ctx) {
        result.put(ctx, ctx.getText());
    }
}
