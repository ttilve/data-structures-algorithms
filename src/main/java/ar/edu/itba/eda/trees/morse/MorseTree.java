package ar.edu.itba.eda.trees.morse;

import java.util.*;

public class MorseTree {

    private static final String EMPTY = "?";

    public static final String MORSE_LEVELS =
            "# " +
            "E T " +
            "I A N M " +
            "S U R W D K G O " +
            "H V F ? L ? P J B X C Y Z Q";

    private Node root;
    private Scanner inputScanner;

    public MorseTree() {
        inputScanner = new Scanner(MORSE_LEVELS);
        inputScanner.useDelimiter("\\s+");

        buildTree();

        inputScanner.close();
    }

    private void buildTree() {
        Queue<NodeHelper> pendingOps = new LinkedList<>();
        String token;

        root = new Node();
        pendingOps.add(new NodeHelper(root, NodeHelper.Action.NOTHING));

        while (inputScanner.hasNext()) {

            token = inputScanner.next();

            NodeHelper aPendingOp = pendingOps.remove();
            Node currentNode = aPendingOp.getNode();

            if (token.equals(EMPTY)) {
                pendingOps.add(new NodeHelper(null, NodeHelper.Action.NOTHING));
                pendingOps.add(new NodeHelper(null, NodeHelper.Action.NOTHING));
            } else {
                switch (aPendingOp.getAction()) {
                    case LEFT:
                        currentNode = currentNode.setLeftTree(new Node());
                        break;
                    case RIGHT:
                        currentNode = currentNode.setRightTree(new Node());
                        break;
                }

                currentNode.data = token;

                pendingOps.add(new NodeHelper(currentNode, NodeHelper.Action.LEFT));
                pendingOps.add(new NodeHelper(currentNode, NodeHelper.Action.RIGHT));
            }
        }

        if (root.data == null)
            root = null;
    }

    public String decode(String morse) {
        if (morse == null || root == null){
            throw new IllegalArgumentException("codigo invalido");
            }

        StringBuilder result = new StringBuilder();
        Node current = root;

        for (int i = 0; i <= morse.length(); i++) {
            if (i == morse.length() || morse.charAt(i) == ' ') {
                if (current == root) {
                    throw new IllegalArgumentException("codigo invalido");
                }
                result.append(current.data);
                current = root;
                continue;
            }

            char c = morse.charAt(i);
            if (c == '.') {
                current = current.left;
            } else if (c == '-') {
                current = current.right;
            }else {
                throw new IllegalArgumentException("simbolo invalido:" + c);
            }

            if (current == null) {
                throw new IllegalArgumentException("codigo invalido");
            }
        }

        return result.toString();
    }

    class Node {
        private String data;
        private Node left;
        private Node right;

        public Node() {
        }

        public Node setLeftTree(Node aNode) {
            left = aNode;
            return left;
        }

        public Node setRightTree(Node aNode) {
            right = aNode;
            return right;
        }
    }
    static class NodeHelper {
        static enum Action { LEFT, RIGHT, NOTHING };

        private Node aNode;
        private Action anAction;

        public NodeHelper(Node aNode, Action anAction ) {
            this.aNode= aNode;
            this.anAction= anAction;
        }

        public Node getNode() {
            return aNode;
        }

        public Action getAction() {
            return anAction;
        }
    }

    public static void main(String[] args) {
        MorseTree mt = new MorseTree();

        String res = mt.decode(".- .-.. --. --- .-. .. - -- --- ...");
        System.out.println(res);
    }
}
