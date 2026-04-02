import generated.MiniCBaseListener;
import generated.MiniCParser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTreeProperty;

public class MiniCUglyPrinter extends MiniCBaseListener {
    public StringBuilder uglyResult = new StringBuilder();
    ParseTreeProperty<String> texts = new ParseTreeProperty<>();

    public void setText(ParserRuleContext ctx, String s) {
        texts.put(ctx, s);
    }
    public String getText(ParserRuleContext ctx) {
        return texts.get(ctx);
    }

    @Override public void exitProgram(MiniCParser.ProgramContext ctx) {
        for (MiniCParser.DeclContext decl : ctx.decl()) {
            uglyResult.append(getText(decl));
            uglyResult.append(" ");
        }
    }

    @Override public void exitDecl(MiniCParser.DeclContext ctx) {
        if (ctx.var_decl() != null) {
            setText(ctx, getText(ctx.var_decl()));
        } else if (ctx.fun_decl() != null) {
            setText(ctx, getText(ctx.fun_decl()));
        }
    }

    @Override public void exitVar_decl(MiniCParser.Var_declContext ctx) {
        if (ctx.getChildCount() == 3) {
            String type = ctx.type_spec().getText();
            String ident = ctx.IDENT().getText();
            setText(ctx, type + " " + ident + " ;");
        }
        else if (ctx.getChild(2).getText().equals("=")) {
            String type = ctx.type_spec().getText();

            String ident = ctx.IDENT().getText();
            String lit = ctx.LITERAL().getText();
            setText(ctx, type + " " + ident + " = " + lit + " ;");
        }
        else {
            String type = ctx.type_spec().getText();
            String ident = ctx.IDENT().getText();
            String size = ctx.LITERAL().getText();
            setText(ctx, type + " " + ident + " [ " + size + " ] ;");
        }
    }

    @Override public void exitWhile_stmt(MiniCParser.While_stmtContext ctx) {
        String cond = getText(ctx.expr());
        String body = getText(ctx.stmt());
        setText(ctx, "while ( " + cond + " ) " + body);
    }

    @Override public void exitExpr_stmt(MiniCParser.Expr_stmtContext ctx) {
        String e = getText(ctx.expr());
        setText(ctx, e + " ;");
    }

    @Override public void exitStmt(MiniCParser.StmtContext ctx) {
        if (ctx.expr_stmt() != null) {
            setText(ctx, getText(ctx.expr_stmt()));
        } else if (ctx.compound_stmt() != null) {
            setText(ctx, getText(ctx.compound_stmt()));
        } else if (ctx.while_stmt() != null) {
            setText(ctx, getText(ctx.while_stmt()));
        } else if (ctx.return_stmt() != null) {
            setText(ctx, getText(ctx.return_stmt()));
        } else if (ctx.if_stmt() != null) {
            setText(ctx, getText(ctx.if_stmt()));
        }
    }

    @Override public void exitCompound_stmt(MiniCParser.Compound_stmtContext ctx) {
        String stmts = "";
        String localDecls = "";

        for( MiniCParser.Local_declContext localDecl : ctx.local_decl()) {
            localDecls = localDecls + getText(localDecl) + " ";
        }
        if(localDecls.length() > 0) {
            localDecls = localDecls.substring(0, localDecls.length() - 1);
            stmts = localDecls + " ";
        }

        for (MiniCParser.StmtContext stmt : ctx.stmt()) {
            stmts = stmts + getText(stmt) + " ";
        }
        if (stmts.length() > 0) {
            stmts = stmts.substring(0, stmts.length() - 1);
        }

        String close = stmts.length() > 0 ? " }" : "}";
        setText(ctx, "{ " + stmts + close);
    }

    @Override public void exitLocal_decl(MiniCParser.Local_declContext ctx) {
        if (ctx.getChildCount() == 3) {
            String type = ctx.type_spec().getText();
            String ident = ctx.IDENT().getText();
            setText(ctx, type + " " + ident + " ;");
        }
        else if (ctx.getChild(2).getText().equals("=")) {
            String type = ctx.type_spec().getText();
            String ident = ctx.IDENT().getText();
            String lit = ctx.LITERAL().getText();
            setText(ctx, type + " " + ident + " = " + lit + " ;");
        }
        else {
            String type = ctx.type_spec().getText();
            String ident = ctx.IDENT().getText();
            String size = ctx.LITERAL().getText();
            setText(ctx, type + " " + ident + " [ " + size + " ] ;");
        }
    }

    @Override public void exitReturn_stmt(MiniCParser.Return_stmtContext ctx) {
        if (ctx.getChildCount() == 3) {
            String expr = getText(ctx.expr());
            setText(ctx, "return " + expr + " ;");
        } else {
            setText(ctx, "return ;");
        }
    }

    @Override public void exitIf_stmt(MiniCParser.If_stmtContext ctx) {
        String cond = getText(ctx.expr());
        String thenStmt = getText(ctx.stmt(0));
        String result = "if ( " + cond + " ) " + thenStmt;
        if (ctx.getChildCount() == 7) {
            String elseStmt = getText(ctx.stmt(1));
            result = result + " else " + elseStmt;
        }
        setText(ctx, result);
    }

    @Override public  void exitFun_decl(MiniCParser.Fun_declContext ctx) {
        String type   = ctx.type_spec().getText();
        String ident  = ctx.IDENT().getText();
        String params = getText(ctx.params());
        String body   = getText(ctx.compound_stmt());
        String close = params.length() > 0 ? " ) " : ") ";
        setText(ctx, type + " " + ident + " ( " + params + close + body);
    }

    @Override public  void exitExpr(MiniCParser.ExprContext ctx) {
        if (ctx.LITERAL() != null) {
            setText(ctx, ctx.LITERAL().getText());
        }
        else if (ctx.IDENT() != null) {
            if (ctx.getChildCount() == 1) {
                setText(ctx, ctx.IDENT().getText());
            }
            else if (ctx.getChildCount() == 3) {
                String ident = ctx.IDENT().getText();
                String expr = getText(ctx.expr(0));
                setText(ctx, ident + " = " + expr);
            }
            else if (ctx.getChildCount() == 4) {
                if (ctx.getChild(2).getText().equals("[")) {
                    String ident = ctx.IDENT().getText();
                    String expr = getText(ctx.expr(0));
                    setText(ctx, ident + " [ " + expr + " ]");
                } else {
                    String ident = ctx.IDENT().getText();
                    String args  = getText(ctx.args());
                    String close = args.length() > 0 ? " )" : ")";
                    setText(ctx, ident + " ( " + args + close);
                }
            }
            else {
                String ident = ctx.IDENT().getText();
                String expr1 = getText(ctx.expr(0));
                String expr2 = getText(ctx.expr(1));
                setText(ctx, ident + " [ " + expr1 + " ] = " + expr2);
            }
        }
        else if (ctx.getChildCount() == 2) {
            String expr = getText(ctx.expr(0));
            String op   = ctx.getChild(0).getText();
            setText(ctx, op + " " + expr);
        }
        else if (ctx.getChildCount() == 3) {
            if (ctx.getChild(0).getText().equals("(")) { // ( expr )
                String expr = getText(ctx.expr(0));
                setText(ctx, "( " + expr + " )");
            } else {
                String left = getText(ctx.expr(0));
                String op   = ctx.getChild(1).getText();
                String right= getText(ctx.expr(1));
                setText(ctx, left + " " + op + " " + right);
            }
        }
    }

    @Override public void exitParams(MiniCParser.ParamsContext ctx) {
        String params = "";
        for (MiniCParser.ParamContext param : ctx.param()) {
            params = params + getText(param) + " , ";
        }
        if (params.length() > 0) {
            params = params.substring(0, params.length() - 2);
        }
        setText(ctx, params);
    }

    @Override public void exitParam(MiniCParser.ParamContext ctx) {
        String type = ctx.type_spec().getText();
        String ident = ctx.IDENT().getText();
        if (ctx.getChildCount() == 4) {
            setText(ctx, type + " " + ident + " [ ]");
        } else {
            setText(ctx, type + " " + ident);
        }
    }

    @Override public void exitArgs(MiniCParser.ArgsContext ctx) {
        String args = "";
        for (MiniCParser.ExprContext expr : ctx.expr()) {
            args = args + getText(expr) + " , ";
        }
        if (args.length() > 0) {
            args = args.substring(0, args.length() - 3);
        }
        setText(ctx, args);
    }
}
