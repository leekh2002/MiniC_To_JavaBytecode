import generated.MiniCBaseListener;
import generated.MiniCParser;
import org.antlr.v4.runtime.tree.ParseTreeProperty;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TypeChecker extends MiniCBaseListener {
    ParseTreeProperty<String> exprType = new ParseTreeProperty<>();
    public Map<String, String> varType = new HashMap<>();
    public Map<String, Pair<List<String>, String>> funcType = new HashMap<>();
    public String currentFunc = null;
    Boolean hasTypeError = false;

    public void error(String msg) {
        hasTypeError = true;
        System.err.println(msg);
        System.exit(0);
    }

    @Override public void enterProgram(MiniCParser.ProgramContext ctx) {
        funcType.put("print", new Pair<>(List.of("int"), "void"));
        funcType.put("scan", new Pair<>(new ArrayList<>(), "int"));
    }

    @Override public void enterFun_decl(MiniCParser.Fun_declContext ctx) {
        String returnType = ctx.type_spec().getText();
        String funcName = ctx.IDENT().getText();
        List<String> paramList = new ArrayList<>();

        for (MiniCParser.ParamContext paramCtx : ctx.params().param()) {
            String type = paramCtx.type_spec().getText();
            if (paramCtx.getChildCount() == 4) {
                type += "[]";
            }
            paramList.add(type);
            varType.put(paramCtx.IDENT().getText(), type);

        }
        currentFunc = funcName;
        funcType.put(funcName, new Pair<>(paramList, returnType));
    }

    @Override public void exitLocal_decl(MiniCParser.Local_declContext ctx) {
        String type = ctx.type_spec().getText();
        String varName = ctx.IDENT().getText();
        if (ctx.getChild(2).getText().equals("[")) {
            varType.put(varName, type+"[]");
        } else {
            varType.put(varName, type);
        }
    }

    @Override public void exitReturn_stmt(MiniCParser.Return_stmtContext ctx) {
        String expectedType = funcType.get(currentFunc).second;
        if (ctx.getChildCount() == 3) {
            String returnType = exprType.get(ctx.expr());
            if (!expectedType.equals(returnType)) {
                error("Type error: Function '" + currentFunc + "' expects return type "
                        + expectedType + ", but got " + returnType + ".");
            }
        } else {
            if (!expectedType.equals("void")) {
                error("Type error: Function '" + currentFunc + "' expects return type "
                        + expectedType + ", but got void.");
            }
        }
    }

    @Override public void exitExpr(MiniCParser.ExprContext ctx) {

        if (ctx.getChildCount() == 3 &&
                ctx.getChild(0) instanceof MiniCParser.ExprContext &&
                ctx.getChild(2) instanceof MiniCParser.ExprContext) {
            String leftType = exprType.get(ctx.getChild(0));
            String rightType = exprType.get(ctx.getChild(2));
            String op = ctx.getChild(1).getText();

            if (op.equals("and") || op.equals("or")){
                if (!leftType.equals("bool") || !rightType.equals("bool")) {
                    error("Type error: Operator '" + op + "' requires boolean operands.");
                }
                exprType.put(ctx, "bool");
                return;
            }

            if (!leftType.equals("int") || !rightType.equals("int")) {
                error("Type error: Operator '" + op + "' requires integer operands.");
            }

            if (op.equals("==") || op.equals("!=") || op.equals("<") || op.equals(">") ||
                op.equals("<=") || op.equals(">=")) {
                exprType.put(ctx, "bool");
            } else {
                exprType.put(ctx, "int");

            }
        } else if (ctx.getChildCount() == 2) {
            String operandType = exprType.get(ctx.getChild(1));
            String op = ctx.getChild(0).getText();

            if (op.equals("!")) {
                if (!operandType.equals("bool")) {
                    error("Type error: Unary operator '!' requires boolean operand.");
                }
                exprType.put(ctx, "bool");
                return;
            }

            if (!operandType.equals("int")) {
                error("Type error: Unary operator '" + op + "' requires integer operand.");
            }
            exprType.put(ctx, "int");

        } else if (ctx.getChildCount() == 3 && ctx.getChild(1).getText().equals("=")) {
            String varName = ctx.getChild(0).getText();
            String valueType = exprType.get(ctx.getChild(2));

            if (varType.containsKey(varName)) {
                String varDeclaredType = varType.get(varName);
                if (!varDeclaredType.equals(valueType)) {
                    error("Type error: Cannot assign " + valueType + " to variable '"
                            + varName + "' of type " + varDeclaredType + ".");
                }
            } else {
                error("error: Undeclared variable '" + varName + "'.");
            }
            exprType.put(ctx, "int");
        } else if(ctx.getChildCount() == 4 && ctx.getChild(1).getText().equals("(")) {
            String funcName = ctx.getChild(0).getText();
            if (!funcType.containsKey(funcName)) {
                error("error: Undeclared function '" + funcName + "'.");
            }
            List<String> paramList = funcType.get(funcName).first;
            int argCount = ctx.args().expr().size();
            if (paramList.size() != argCount) {
                error("Type error: Function '" + funcName + "' expects " +
                        paramList.size() + " arguments, but " + argCount + " were provided.");
            }
            for (int i = 0; i < argCount; i++) {
                String argType = exprType.get(ctx.args().expr(i));
                String paramType = paramList.get(i);
                if (!argType.equals(paramType)) {
                    error("Type error: Argument " + (i + 1) + " of function '" +
                            funcName + "' expects type " + paramType + ", but got " + argType + ".");
                }
            }

            exprType.put(ctx, funcType.get(funcName).second);

        } else if (ctx.getChildCount() == 4 && ctx.getChild(1).getText().equals("[")) {
            String varName = ctx.getChild(0).getText();
            String indexType = exprType.get(ctx.getChild(2));
            if (!indexType.equals("int")) {
                error("Type error: Array index must be of type int.");
            }
            if (varType.containsKey(varName)) {
                String varDeclaredType = varType.get(varName);
                if (varDeclaredType.endsWith("[]")) {
                    exprType.put(ctx, varDeclaredType.substring(0, varDeclaredType.length() - 2));
                } else {
                    error("Type error: Variable '" + varName + "' is not an array.");
                }
            } else {
                error("error: Undeclared variable '" + varName + "'.");
            }

        } else if (ctx.getChildCount() == 1) {
            if (ctx.LITERAL() != null) {
                exprType.put(ctx, "int");
            } else if (ctx.IDENT() != null) {
                String varName = ctx.IDENT().getText();
                if (varType.containsKey(varName)) {
                    exprType.put(ctx, varType.get(varName));

                } else {
                    error("error: Undeclared variable '" + varName + "'.");
                }
            }
        } else if (ctx.getChildCount() == 3 && ctx.getChild(0).getText().equals("(")) {
            String innerType = exprType.get(ctx.getChild(1));
            exprType.put(ctx, innerType);
        } else {
            //TODO: array support
            String varName = ctx.getChild(0).getText();
            String indexType = exprType.get(ctx.getChild(2));
            if (!indexType.equals("int")) {
                error("Type error: Array index must be of type int.");
            }
            if (varType.containsKey(varName)) {
                String varDeclaredType = varType.get(varName);
                if (varDeclaredType.endsWith("[]")) {
                    exprType.put(ctx, varDeclaredType.substring(0, varDeclaredType.length() - 2));
                } else {
                    error("Type error: Variable '" + varName + "' is not an array.");
                }
            } else {
                error("error: Undeclared variable '" + varName + "'.");
            }
        }
    }
}
