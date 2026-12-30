package ar.edu.itba.eda.trees.expression;

import java.util.Scanner;
import  java.util.HashMap;
import java.util.Map;

public class ExpTree implements ExpressionService {

    private Node root;
    private final Map<String, Double> variables; //ej 5

    // sin variables: sirve para expresiones que solo tienen constantes
    public ExpTree() {
        this(new HashMap<>());
    }

    // variables: nombre -> valor, para las que aparezcan en la expresion
    public ExpTree(Map<String, Double> variables) {
        this.variables = new HashMap<>(variables);
        System.out.print("Introduzca la expresión en notación infija con todos los paréntesis y blancos: ");

        // token analyzer
        Scanner inputScanner = new Scanner(System.in).useDelimiter("\\n");
        String line = inputScanner.nextLine();
        inputScanner.close();

        buildTree(line);
    }

    private void buildTree(String line) {
          // space separator among tokens
          Scanner lineScanner = new Scanner(line).useDelimiter("\\s+");
          root= new Node(lineScanner);
          lineScanner.close();
    }

    @Override
    public void preorder() {
        root.preorder();
        System.out.println();
    }

    @Override
    public void inorder() {
        root.inorder();
        System.out.println();
    }

    @Override
    public void postorder() {
        root.postorder();
        System.out.println();
    }

    @Override
    public double eval() {
        return root.eval(variables);
    }

    static final class Node {
        private String data;
        private Node left, right;

        private Scanner lineScanner;

        public Node(Scanner theLineScanner) {
            lineScanner= theLineScanner;

            Node auxi = buildExpression();
            data= auxi.data;
            left= auxi.left;
            right= auxi.right;

            if (lineScanner.hasNext() )
                throw new RuntimeException("Bad expression");
        }

        private Node()  {
        }

        private Node buildExpression() {
            //el lineScanner arranca con el primer token de la expresion, si no tiene siguiente es que la expresion es un elemento solo, ya sea un parentesis ( o un numero, y eso no es una expresion valida
            if (!lineScanner.hasNext()) {
                throw new RuntimeException("Bad expression: unexpected end");
            }

            //defino el token y voy a ir recorriendo toda la expresion cone esto
            String token = lineScanner.next();
            Node node = new Node();

            // E -> cte
            if (Utils.isConstant(token)) {
                node.data = token;
                return node;
            }

            // E -> var
            if (Utils.isVariable(token)) {
                node.data = token;
                return node;
            }

            // E -> ( E op E )
            if (Utils.isOpenParenthesis(token)) {
                node.left = buildExpression();

                if (!lineScanner.hasNext()) {
                    throw new OperandException("Missing operator");
                }
                String op = lineScanner.next();
                if (!Utils.isOperator(op)) {
                    throw new OperandException("Invalid operator: " + op);
                }
                node.data = op;

                node.right = buildExpression();

                if (!lineScanner.hasNext() || !Utils.isCloseParenthesis(lineScanner.next())) {
                    throw new IncorrectParenthesisException("Missing closing parenthesis");
                }
                return node;
            }

            // Cualquier otro token (")" suelto, operador donde va un operando, basura)
            if (Utils.isCloseParenthesis(token)) {
                throw new IncorrectParenthesisException("Unexpected closing parenthesis");
            }
            throw new OperandException("Unexpected token: " + token);
        }

        private boolean isLeaf() {
            return left == null && right == null;
        }

        // raiz, izquierdo, derecho
        private void preorder() {
            System.out.print(data + " ");
            if (left != null) left.preorder();
            if (right != null) right.preorder();
        }

        // izquierdo, derecho, raiz
        private void postorder() {
            if (left != null) left.postorder();
            if (right != null) right.postorder();
            System.out.print(data + " ");
        }

        // izquierdo, raiz, derecho, con parentesis alrededor de cada operacion
        private void inorder() {
            if (isLeaf()) {
                System.out.print(data + " ");
                return;
            }
            System.out.print("( ");
            left.inorder();
            System.out.print(data + " ");
            right.inorder();
            System.out.print(") ");
        }

        // evalua los dos hijos y despues aplica el operador (como un postorder)
        // evalua los dos hijos y despues aplica el operador (como un postorder)
        private double eval(Map<String, Double> variables) {
            if (isLeaf()) {
                if (Utils.isConstant(data)) {
                    return Utils.getDoubleConstant(data);
                }
                Double value = variables.get(data);
                if (value == null) {
                    throw new IllegalArgumentException("Undefined variable: " + data);
                }
                return value;
            }
            double l = left.eval(variables);
            double r = right.eval(variables);
            switch (data) {
                case "+": return l + r;
                case "-": return l - r;
                case "*": return l * r;
                case "/": return l / r;
                case "^": return Math.pow(l, r);
                default: throw new IllegalStateException("Unknown operator: " + data);
            }
        }

    }  // end Node class

    // hasta que armen los testeos
    public static void main(String[] args) {
        ExpressionService myExp = new ExpTree();

    }

}  // end ExpTree class
