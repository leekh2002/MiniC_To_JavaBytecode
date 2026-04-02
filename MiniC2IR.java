import generated.MiniCBaseListener;
import generated.MiniCParser;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeProperty;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MiniC2IR extends MiniCBaseListener {
    public StringBuilder sb = new StringBuilder();
    public int labelCount = 0;
    public int tempCount = 0;
    public boolean isDestTemp = false;
    public boolean isError = false;
    public String dest = "";
    public Map<String, String> varTable = new HashMap<>();
    public List<String> funcTable = new ArrayList<>();
    public Map<String, String> binary_operators = Map.ofEntries(
            Map.entry("+", "add"),
            Map.entry("-", "sub"),
            Map.entry("*", "mul"),
            Map.entry("/", "div"),
            Map.entry("<", "lt"),
            Map.entry(">", "gt"),
            Map.entry("<=", "leq"),
            Map.entry(">=", "geq"),
            Map.entry("==", "eq"),
            Map.entry("!=", "neq"),
            Map.entry("and", "and"),
            Map.entry("or", "or"),
            Map.entry("%", "mod")
    );

    public Map<String, String> unary_operators = Map.ofEntries(
            Map.entry("-", "neg"),
            Map.entry("+", "pos"),
            Map.entry("!", "not"),
            Map.entry("++", "inc"),
            Map.entry("--", "dec")
    );

    public Map<String, String> type_map = Map.ofEntries(
            Map.entry("int", "I"),
            Map.entry("void", "V")
    );
    ParseTreeProperty<String> result = new ParseTreeProperty<>();
    ParseTreeProperty<String> temp = new ParseTreeProperty<>();


    @Override public void exitProgram(MiniCParser.ProgramContext ctx) {
        for (MiniCParser.DeclContext decl : ctx.decl()) {
            sb.append(result.get(decl));
            sb.append("\n");
        }
    }

    @Override public void exitDecl(MiniCParser.DeclContext ctx) {
        ParseTree tree = ctx.getChild(0);
        result.put(ctx, result.get(tree));
    }

    @Override public void exitType_spec(MiniCParser.Type_specContext ctx) {
        if (ctx.getText().equals("int")) {
            result.put(ctx, "I");
        } else {
            result.put(ctx, "V");
        }
    }

    @Override public void exitVar_decl(MiniCParser.Var_declContext ctx) {
        String type = result.get(ctx.type_spec());
        String ident = ctx.IDENT().getText();
        if (ctx.getChildCount() == 5) {
            String lit = ctx.LITERAL().getText();
            result.put(ctx, ident + " = " + lit + "\n");
        } else if (ctx.getChildCount() == 6) {
        } else {
            result.put(ctx, "");
        }
    }

    @Override public void enterWhile_stmt(MiniCParser.While_stmtContext ctx) {
    }

    @Override public void exitWhile_stmt(MiniCParser.While_stmtContext ctx) {
        String cond = result.get(ctx.expr());
        String body = result.get(ctx.stmt());
        result.put(ctx, "L" + labelCount + ":\n" +
                cond + "\n" +
                "t" + tempCount + " = " + temp.get(ctx.expr()) + "\n" +
                "t" + (tempCount+1) + " = not t" + tempCount + "\n" +
                "cjump t" + (tempCount+1) + " L" + (labelCount+1) + "\n" +
                body + "\n" +
                "jump L" + labelCount + "\n" +
                "L" + (labelCount+1) + ":\n");
        tempCount+=2;
        labelCount+=2;
    }

    @Override public void exitExpr_stmt(MiniCParser.Expr_stmtContext ctx) {
        String e = result.get(ctx.expr());
        result.put(ctx, e + "\n");
    }

    @Override public void exitStmt(MiniCParser.StmtContext ctx) {
        if (ctx.expr_stmt() != null) {
            result.put(ctx, result.get(ctx.expr_stmt()));
        } else if (ctx.while_stmt() != null) {
            result.put(ctx, result.get(ctx.while_stmt()));
        } else if (ctx.compound_stmt() != null) {
            result.put(ctx, result.get(ctx.compound_stmt()));
        } else if (ctx.return_stmt() != null) {
            result.put(ctx, result.get(ctx.return_stmt()));
        } else if (ctx.if_stmt() != null) {
            result.put(ctx, result.get(ctx.if_stmt()));
        }
    }

    @Override public void enterCompound_stmt(MiniCParser.Compound_stmtContext ctx) {

    }

    @Override public void exitCompound_stmt(MiniCParser.Compound_stmtContext ctx) {
        String stmts = "";
        String localDecls = "";

        for (MiniCParser.Local_declContext localDecl : ctx.local_decl()) {
            localDecls = localDecls + result.get(localDecl) + "\n";
        }

        for (MiniCParser.StmtContext stmt : ctx.stmt()) {
            stmts = stmts + result.get(stmt);
        }

        result.put(ctx, localDecls + stmts);
    }

    @Override public void exitLocal_decl(MiniCParser.Local_declContext ctx) {
        String type = result.get(ctx.type_spec());
        String ident = ctx.IDENT().getText();
        if (ctx.getChildCount() == 5) {
            String lit = ctx.LITERAL().getText();
            varTable.put(ident, lit);
            result.put(ctx, ident + " = " + lit + "\n");
        } else if (ctx.getChildCount() == 3) {
            varTable.put(ident, null);
            result.put(ctx, "");
        } else {
            String size = ctx.LITERAL().getText();
            varTable.put(ident, size);
            result.put(ctx, ident + " = new " + type + "[" + size + "]\n");
        }
    }

    @Override public void exitReturn_stmt(MiniCParser.Return_stmtContext ctx) {
        String retT = "";
        String retExpr = "";
        if (ctx.expr() != null) {
            retExpr = result.get(ctx.expr());
            retT = temp.get(ctx.expr());
        }
        result.put(ctx, retExpr + "return " + retT + "\n");
    }

    @Override public void exitIf_stmt(MiniCParser.If_stmtContext ctx) {
        String cond = result.get(ctx.expr());
        String thenStmt = result.get(ctx.stmt(0));
        if (ctx.getChildCount() == 5) {
            result.put(ctx, cond + "t" + tempCount + " = " + temp.get(ctx.expr()) + "\n" +
                    "t" + (tempCount+1) + " = not t" + tempCount + "\n" +
                    "cjump t" + (tempCount+1) + " L" + labelCount + "\n" +
                    thenStmt + "\n" +
                    "L" + labelCount + ":\n");
            tempCount+=2;
            labelCount++;
        } else {
            String elseStmt = result.get(ctx.stmt(1));
            result.put(ctx, cond + "t" + tempCount + " = " + temp.get(ctx.expr()) + "\n" +
                    "t" + (tempCount+1) + " = not t" + tempCount + "\n" +
                    "cjump t" + (tempCount+1) + " L" + labelCount + "\n" +
                    "L" + (labelCount+1) + ":\n" +
                    thenStmt + "\n" +
                    "jump L" + (labelCount+2) + "\n" +
                    "L" + labelCount + ":\n" +
                    elseStmt + "\n" +
                    "L" + (labelCount+2) + ":\n");
            tempCount+=2;
            labelCount+=3;
        }
    }

    @Override public void enterFun_decl(MiniCParser.Fun_declContext ctx) {
        String ident = ctx.IDENT().getText();
        String params = result.get(ctx.params());
        varTable = new HashMap<>();

        for (MiniCParser.ParamContext param : ctx.params().param()) {
            String paramType = result.get(param);
            String paramIdent = param.IDENT().getText();
            varTable.put(paramIdent, "");
        }

        funcTable.add(ident);
    }

    @Override public void exitFun_decl(MiniCParser.Fun_declContext ctx) {
        String retType = result.get(ctx.type_spec());
        String ident = ctx.IDENT().getText();
        String params = result.get(ctx.params());
        String body = result.get(ctx.compound_stmt());


        result.put(ctx, "function " + ident + "(" + params + ")" + retType + "\n" + body + "\nend function\n");
    }

    @Override public void exitExpr(MiniCParser.ExprContext ctx) {
        RuleContext parent = ctx.getParent();

        if (parent instanceof MiniCParser.ExprContext && parent.getChildCount() == 3 && parent.getChild(1).getText().equals("=")) {
            isDestTemp = false;
            dest = parent.getChild(0).getText();

        } else {
            isDestTemp = true;
            dest = "";
        }

        if (ctx.getChildCount() == 3 &&
                ctx.getChild(0) instanceof MiniCParser.ExprContext &&
                ctx.getChild(2) instanceof MiniCParser.ExprContext) {
            String left = result.get(ctx.expr(0));
            String right = result.get(ctx.expr(1));

            String left_temp = temp.get(ctx.expr(0));
            String op = ctx.getChild(1).getText();
            op = binary_operators.get(op);
            String right_temp = temp.get(ctx.expr(1));

            if (isDestTemp) {
                result.put(ctx, left + right + "t" + tempCount + " = " + left_temp + " " + op + " " + right_temp + "\n");
                temp.put(ctx, "t" + tempCount);
                tempCount++;
            } else {
                result.put(ctx, left + right + dest + " = " + left_temp + " " + op + " " + right_temp + "\n");
                temp.put(ctx, dest);
            }
        } else if (ctx.getChildCount() == 2) {
            String op = ctx.getChild(0).getText();
            op = unary_operators.get(op);
            String expr_temp = temp.get(ctx.expr(0));

            if (isDestTemp) {
                result.put(ctx, result.get(ctx.expr(0)) + "t" + tempCount + " = " + op + " " + expr_temp + "\n");
                temp.put(ctx, "t" + tempCount);
                tempCount++;
            } else {
                result.put(ctx, result.get(ctx.expr(0)) + dest + " = " + op + " " + expr_temp + "\n");
                temp.put(ctx, dest);
            }
        } else if (ctx.getChildCount() == 3 && ctx.getChild(1).getText().equals("=")) {
            String ident = ctx.IDENT().getText();
            String expr = result.get(ctx.expr(0));
            String expr_temp = temp.get(ctx.expr(0));

            if (!varTable.containsKey(ident)) {
                isError = true;
                System.out.println("error: Undeclared variable "+ ident);
            } else {
                varTable.put(ident, "initialized");
            }

            result.put(ctx, expr);
            temp.put(ctx, ident);
        } else if (ctx.getChildCount() == 4 && ctx.getChild(1).getText().equals("(")) {
            String ident = ctx.IDENT().getText();
            String args_temp = "";
            String argsExpr = result.get(ctx.args());
            for (MiniCParser.ExprContext arg : ctx.args().expr()) {
                args_temp = args_temp + temp.get(arg) + ", ";
            }
            if (args_temp.length() > 0) {
                args_temp = args_temp.substring(0, args_temp.length() - 2);
            }
            if (!funcTable.contains(ident) && !ident.equals("print") && !ident.equals("scan")) {
                isError = true;
                System.out.println("error: Undeclared function" + ident);
            }

            if (isDestTemp) {
                result.put(ctx, argsExpr + "t" + tempCount + " = call " + ident + "(" + args_temp + ")\n");
                temp.put(ctx, "t" + tempCount);
                tempCount++;
            } else {
                result.put(ctx, argsExpr + dest + " = call " + ident + "(" + args_temp + ")\n");
                temp.put(ctx, dest);
            }
        } else if (ctx.getChildCount() == 4 && ctx.getChild(1).getText().equals("[")) {
            String ident = ctx.IDENT().getText();
            String index = result.get(ctx.expr(0));
            String index_temp = temp.get(ctx.expr(0));

            String exprInst = index + "t" + tempCount + " = addr " + ident + "\n" +
                    "t" + (tempCount+1) + " = " + index_temp + "\n" +
                    "t" + (tempCount+2) + " = " + "t" + (tempCount+1) + " mul 4" + "\n" +
                    "t" + (tempCount+3) + " = " + "t" + tempCount + " add " + "t" + (tempCount+2) + "\n";

            if (isDestTemp) {
                exprInst += "t" + (tempCount+4) + " = [t" + (tempCount+3) + "]\n";
                temp.put(ctx, "t" + (tempCount+4));
                tempCount += 5;
            } else {
                exprInst += dest + " = [t" + (tempCount+3) + "]\n";
                temp.put(ctx, dest);
                tempCount += 4;
            }
            result.put(ctx, exprInst);


        } else if (ctx.getChildCount() == 1) {
            String single = "";
            if (ctx.LITERAL() != null) {
                single = ctx.LITERAL().getText();
            } else if (ctx.IDENT() != null) {
                if (!varTable.containsKey(ctx.IDENT().getText()) || varTable.get(ctx.IDENT().getText()) == null) {
                    isError = true;
                    System.out.println("error: uninitialized variable " + ctx.IDENT().getText());
                }

                single = ctx.IDENT().getText();
            }

            if (isDestTemp) {
                result.put(ctx, "");
                temp.put(ctx, single);
            } else {
                result.put(ctx, dest + " = " + single + "\n");
                temp.put(ctx, dest);
            }
        } else if (ctx.getChildCount() == 3 && ctx.getChild(0).getText().equals("(")) {
            String expr = result.get(ctx.expr(0));
            String expr_temp = temp.get(ctx.expr(0));

            if (isDestTemp) {
                result.put(ctx, expr);
                temp.put(ctx, expr_temp);
            } else {
                result.put(ctx, expr + dest + " = " + expr_temp + "\n");
                temp.put(ctx, dest);
            }
        } else {
            String ident = ctx.IDENT().getText();
            String index = result.get(ctx.expr(0));
            String expr = result.get(ctx.expr(1));
            String expr_temp = temp.get(ctx.expr(1));
            String index_temp = temp.get(ctx.expr(0));

            if (!varTable.containsKey(ident)) {
                isError = true;
                System.out.println("error: Undeclared variable "+ ident);
            }

            //TODO: array support
            String exprInst = expr + index + "t" + tempCount + " = addr " + ident + "\n" +
                    "t" + (tempCount+1) + " = " + index_temp + "\n" +
                    "t" + (tempCount+2) + " = " + "t" + (tempCount+1) + " mul 4" + "\n" +
                    "t" + (tempCount+3) + " = " + "t" + tempCount + " add " + "t" + (tempCount+2) + "\n" +
                    "t" + (tempCount+4) + " = " + expr_temp + "\n" +
                    "[t" + (tempCount+3) + "] = t" + (tempCount+4) + "\n";

            result.put(ctx, exprInst);
            temp.put(ctx, "[" + (tempCount+3) + "]");
            tempCount+=5;
        }
    }

    @Override public void exitParams(MiniCParser.ParamsContext ctx) {
        String params = "";
        for (MiniCParser.ParamContext param : ctx.param()) {
            String type = result.get(param);
            params = params + type + " ";
        }
        if (params.length() > 0) {
            params = params.substring(0, params.length() - 1);
        }
        result.put(ctx, params);
    }

    @Override public void exitParam(MiniCParser.ParamContext ctx) {
        String type = type_map.get(ctx.type_spec().getText());
        String ident = ctx.IDENT().getText();

        if (ctx.getChildCount() == 4) {
            type = type + "[]";
        }
        result.put(ctx, type + " " + ident);
    }

    @Override public void exitArgs(MiniCParser.ArgsContext ctx) {
        String args = "";
        for (MiniCParser.ExprContext expr : ctx.expr()) {
            args = args + result.get(expr);
        }
        result.put(ctx, args);
    }
}
