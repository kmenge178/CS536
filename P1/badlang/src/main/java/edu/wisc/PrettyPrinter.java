package edu.wisc;
import java.util.List;
import java.util.ArrayList;

public class PrettyPrinter implements Expr.Visitor<String>, Stmt.Visitor<String> {
    private int indentLevel = 0;
    private static final String INDENT = "  ";

    public String print(Expr expr) {
        return expr.accept(this);
    }

    public String print(Stmt stmt) {
        return stmt.accept(this);
    }

    private String indent() {
        return INDENT.repeat(indentLevel);
    }

    // Implement all expression visitor methods
    //called when the AST contains a binary operation node
    @Override
    public String visitBinaryExpr(Expr.Binary expr) {
        String left = expr.left.accept(this);
        String right = expr.right.accept(this);
        String op = expr.operator.toString();

        return left + " " + op + " " + right;
        //Implement binary expression printing
        // Example: (left operator right)
    }

    //called when the visitor walks into a ltieral node is the AST
    @Override
    public String visitLiteralExpr(Expr.Literal expr) {
        Object v = expr.value;
        if (v==null) return "null";
        if (v instanceof Boolean b) return b ? "true" : "false";
        return String.valueOf(v);
    }

    @Override
    public String visitUnaryExpr(Expr.Unary expr) {
        // Implement unary expression printing
        //irst get operator string
        String op = expr.operator.getSymbol();
        //get the right hand expression
        String right = expr.right.accept(this);
        // Example: !flag or -x
        return op + right;
    }
    //this is used when the AST contains a variable 
    @Override
    public String visitVariableExpr(Expr.Variable expr) {
        return expr.name;
    }

    //use when ast contains a function call expression
    @Override
    public String visitCallExpr(Expr.Call expr) {
        //  Implement function call printing
        // Example: functionName(arg1, arg2, arg3)
        String callee = expr.callee.accept(this);
        List <String> argsList = new ArrayList<>();
        for (Expr arg : expr.arguments){
            argsList.add(arg.accept(this));
        }
        String args = String.join(", ", argsList);
        return callee + "(" + args + ")";
    }

    // Implement all statement visitor methods
    @Override
    public String visitReturnStmt(Stmt.Return stmt) {
        //  Implement return statement printing
        // Example: return expression; or return;
        //use this when encountering a return statement
        String exp = "";
        if (stmt.value != null) {
            exp = stmt.value.accept(this);
        }
        return "return " + exp + ";";
    }

    @Override
    public String visitPrintStmt(Stmt.Print stmt) {
        //  Implement print statement printing
        // Example: print expression;
        //return the "print " and whatever expression comes aftr it
        String prntString = stmt.expression.accept(this);
        return "print " + prntString + ";";
    }

    @Override
    public String visitBlockStmt(Stmt.Block stmt) {
        // Implement block printing with proper indentation
        // Example:
        // {
        //   statement1;
        //   statement2;
        // }
        String retString = "{\n";
        //each stmt.statement is a list that needs to be appended
        indentLevel++;
        for (Stmt s : stmt.statements) {
            retString = retString + indent();
            retString = retString + s.accept(this) + "\n";            
        }
        indentLevel--;

        retString = retString + "}";
        return retString;
    }

    @Override
    public String visitIfStmt(Stmt.If stmt) {
        indentLevel++;
        // Implement if statement printing
        // Example: if (condition) thenBranch else elseBranch
        String retStr = "";
        String condition = stmt.condition.accept(this);
        String thenStr = stmt.thenBranch.accept(this);
        String elseStr = "";
        
        if (stmt.elseBranch != null){
            elseStr = stmt.elseBranch.accept(this);
            retStr = "if (" + condition + ") {\n";
            retStr = retStr + indent() + thenStr + "\n" + indent() + "} else {\n" + indent() + elseStr + "\n" + indent() + "}";
        } else {
            retStr = "if (" + condition + ") {\n" + thenStr + "\n}";
        }
        indentLevel--;
        //indentLevel=0;
        return retStr;
    }

    @Override
    public String visitVarStmt(Stmt.Var stmt) {
        String init = "";
        String name = stmt.name;
        String type = stmt.type.toString().toLowerCase();
        if (stmt.initializer != null){
            init = stmt.initializer.accept(this);
            return type + " " + name + " = " + init + ";";
        } else {
            return type + " " + name + ";";
        }
        // Implement variable declaration printing
        // Example: int variableName = initialValue; or bool flag;
       
            
        
        
    }

    @Override
    public String visitWhileStmt(Stmt.While stmt) {
        // Implement while loop printing
        // Example: while (condition) body
        String body = stmt.body.accept(this); //stmt
        String condition = stmt.condition.accept(this); //expr
        
        return "while (" + condition + ") " + body;
        
    }

    @Override
    public String visitExpressionStmt(Stmt.Expression stmt) {
        //Implement expression statement printing
        // Example: expression;
        return stmt.expression.accept(this) + ";";
    }

    @Override
    public String visitFunctionStmt(Stmt.Function stmt) {
        // Implement function printing
        // Example:
        // fun int functionName(int param1, bool param2) {
        //   body statements
        // }
        String functionName = stmt.name;
        String returnType = stmt.returnType.toString();
        String param = "";
        for (int i = 0; i < stmt.params.size(); i++) {
            Stmt.Parameter p = stmt.params.get(i);
            if (i > 0) {
                param = param + ", ";
                param = param + p.type().toString() + " " + p.name();  //get the type of the param, a space, then the name of it. 
            }
        }
        String body = "";
        for (Stmt S : stmt.body){
            body = body + S.accept(this) + "\n";
        }
        String retString = "fun " + returnType.toLowerCase() + " " + functionName + "(" + param + ") {\n " + body + "\n}";  
        return retString;
    }

    @Override
    public String visitAssignStmt(Stmt.Assign stmt) {
        // Implement assignment printing
        // Example: variableName = expression;
        String name = stmt.name;
        String value = stmt.value.accept(this);
        return name + " = " + value + ";";
    }
} 