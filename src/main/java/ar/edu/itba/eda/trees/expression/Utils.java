package ar.edu.itba.eda.trees.expression;

public class Utils {

    static public boolean isConstant(String data) {
        try {
            Double.valueOf(data);
        }
        catch(NumberFormatException e)  {
            return false;
        }
        return true;
    }

    static public double getDoubleConstant(String data) {
        return Double.valueOf(data);
    }

    static public boolean isVariable(String data) {
        return data.matches("[A-Za-z_][A-Za-z0-9_]*");
    }

    static public boolean isOperator(String data) {
        return data.matches("\\+|-|\\^|\\*|/" );
    }

    public static boolean isOpenParenthesis(String data) {
        return data.contentEquals("(");
    }

    public static boolean isCloseParenthesis(String data) {
        return data.contentEquals(")");
    }
}
