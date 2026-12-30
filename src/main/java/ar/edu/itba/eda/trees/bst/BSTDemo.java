package ar.edu.itba.eda.trees.bst;

import ar.edu.itba.eda.trees.bst.BSTreeInterface.Traversal;

public class BSTDemo {

    public static void main(String[] args) {
        BST<Integer> myTree = new BST<>();
        myTree.insert(35);  myTree.insert(74);
        myTree.insert(20);  myTree.insert(22);
        myTree.insert(55);  myTree.insert(15);
        myTree.insert(8);   myTree.insert(27);
        myTree.insert(25);

        System.out.println("\n\nDefault Traversal...\n");
        myTree.forEach(t -> System.out.print(t + " "));

        myTree.setTraversal(Traversal.INORDER);
        System.out.println("\n\nUna vez más INORDER\n");
        myTree.forEach(t -> System.out.print(t + " "));

        myTree.setTraversal(Traversal.BYLEVELS);
        System.out.println("\n\nUna vez más BYLEVELS\n");
        myTree.forEach(t -> System.out.print(t + " "));

        myTree.setTraversal(Traversal.INORDER);
        System.out.println("\n\nUna vez más INORDER\n");
        myTree.forEach(t -> System.out.print(t + " "));
        System.out.println();

        BST<Integer> myTree2 = new BST<>();
        myTree2.insert(50);  myTree2.insert(60);
        myTree2.insert(80);  myTree2.insert(20);
        myTree2.insert(70);  myTree2.insert(40);
        myTree2.insert(44);  myTree2.insert(10);
        myTree2.insert(40);

        System.out.println(myTree2.getOcurrences(40));   // 2
        System.out.println(myTree2.getOcurrences(50));   // 1
        System.out.println(myTree2.getOcurrences(45));   // 0
    }
}
