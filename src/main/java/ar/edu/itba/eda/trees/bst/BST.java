package ar.edu.itba.eda.trees.bst;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

public class BST<T extends Comparable<? super T>> implements BSTreeInterface<T> {

    private Node root;

    // 7.3: si no se setea nada, se itera por niveles
    private Traversal traversal = Traversal.BYLEVELS;

    // ---------- 2.1 insert, version B: BST delega en Node ----------
    @Override
    public void insert(T myData) {
        if (myData == null)
            throw new IllegalArgumentException("El BST no acepta null");

        if (root == null)
            root = new Node(myData);
        else
            root.insert(myData);
    }

    // ---------- 2.1 insert, version A: todo resuelto desde BST ----------
    public void insertFromBST(T myData) {
        if (myData == null)
            throw new IllegalArgumentException("El BST no acepta null");

        root = insertFromBST(root, myData);
    }

    private Node insertFromBST(Node current, T myData) {
        if (current == null)
            return new Node(myData);

        if (myData.compareTo(current.data) <= 0)
            current.left = insertFromBST(current.left, myData);
        else
            current.right = insertFromBST(current.right, myData);

        return current;
    }

    // ---------- 2.2 recorridos ----------
    @Override
    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void preOrder(Node current) {
        if (current == null)
            return;
        System.out.print(current.data + " ");
        preOrder(current.left);
        preOrder(current.right);
    }

    @Override
    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(Node current) {
        if (current == null)
            return;
        postOrder(current.left);
        postOrder(current.right);
        System.out.print(current.data + " ");
    }

    @Override
    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(Node current) {
        if (current == null)
            return;
        inOrder(current.left);
        System.out.print(current.data + " ");
        inOrder(current.right);
    }

    // ---------- 2.2 raiz y altura ----------
    @Override
    public NodeTreeInterface<T> getRoot() {
        return root;
    }

    @Override
    public int getHeight() {
        return getHeight(root);
    }

    // arbol vacio = -1, solo raiz = 0
    private int getHeight(Node current) {
        if (current == null)
            return -1;
        return 1 + Math.max(getHeight(current.left), getHeight(current.right));
    }

    //Ej5
    // ---------- 5.1 contains ----------
// baja por una sola rama: O(altura). Nunca lanza excepcion.
    @Override
    public boolean contains(T myData) {
        if (myData == null)
            return false;

        Node current = root;
        while (current != null) {
            int cmp = myData.compareTo(current.data);
            if (cmp == 0)
                return true;
            current = cmp < 0 ? current.left : current.right;
        }
        return false;
    }

    // ---------- 5.2 maximo y minimo ----------
// el maximo es el nodo mas a la derecha
    @Override
    public T getMax() {
        if (root == null)
            return null;

        Node current = root;
        while (current.right != null)
            current = current.right;
        return current.data;
    }

    // el minimo es el nodo mas a la izquierda
    @Override
    public T getMin() {
        if (root == null)
            return null;

        Node current = root;
        while (current.left != null)
            current = current.left;
        return current.data;
    }

    // ---------- 5.3 recorrido por niveles ----------
    @Override
    public void printByLevels() {
        if (root == null) {
            System.out.println();
            return;
        }

        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.remove();
            System.out.print(current.data + " ");

            if (current.left != null)
                queue.add(current.left);
            if (current.right != null)
                queue.add(current.right);
        }
        System.out.println();
    }

    // ---------- 6.2 borrado (con predecesor inorder) ----------
// si el dato no esta (o es null) no hace nada.
// si esta repetido, borra una sola aparicion.
    @Override
    public void delete(T myData) {
        if (myData == null)
            return;

        root = delete(root, myData);
    }

    // devuelve la raiz del subarbol ya actualizado
    private Node delete(Node current, T myData) {
        if (current == null)
            return null;                                   // no estaba

        int cmp = myData.compareTo(current.data);

        if (cmp < 0) {
            current.left = delete(current.left, myData);
            return current;
        }
        if (cmp > 0) {
            current.right = delete(current.right, myData);
            return current;
        }

        // lo encontre: current es el nodo a borrar

        // regla 1 y 2: hoja (devuelve null) o un solo hijo (sube ese hijo)
        if (current.left == null)
            return current.right;
        if (current.right == null)
            return current.left;

        // regla 3: dos hijos -> predecesor inorder,
        // que es el maximo del subarbol izquierdo (el mas a la derecha)
        Node predecessor = current.left;
        while (predecessor.right != null)
            predecessor = predecessor.right;

        current.data = predecessor.data;                           // piso el dato
        current.left = delete(current.left, predecessor.data);     // borro el predecesor
        return current;
    }

    // ---------- 7.2 version iterativa de inOrder (la del enunciado) ----------
    public void inOrderIter() {
        Deque<Node> stack = new ArrayDeque<>();

        Node current = root;
        while (!stack.isEmpty() || current != null) {
            if (current != null) {
                stack.push(current);
                current = current.left;
            } else {
                Node elementToProcess = stack.pop();
                System.out.print(elementToProcess.data + "\t");
                current = elementToProcess.right;
            }
        }
        System.out.println();
    }

    // ---------- 7.3 elegir el recorrido del iterador ----------
    @Override
    public void setTraversal(Traversal traversal) {
        if (traversal != null)
            this.traversal = traversal;
    }

    // ---------- 7.1 / 7.2 iterator ----------
// cada llamada crea un iterador nuevo, por eso se puede recorrer varias veces
    @Override
    public Iterator<T> iterator() {
        if (traversal == Traversal.INORDER)
            return new InOrderIterator();
        return new ByLevelsIterator();
    }

    // 7.1: misma idea que printByLevels, pero de a un elemento por next()
    private class ByLevelsIterator implements Iterator<T> {

        private final Queue<Node> queue = new ArrayDeque<>();

        ByLevelsIterator() {
            if (root != null)
                queue.add(root);
        }

        @Override
        public boolean hasNext() {
            return !queue.isEmpty();
        }

        @Override
        public T next() {
            if (!hasNext())
                throw new NoSuchElementException();

            Node current = queue.remove();
            if (current.left != null)
                queue.add(current.left);
            if (current.right != null)
                queue.add(current.right);
            return current.data;
        }
    }

    // 7.2: misma idea que inOrderIter(), pero cortando en cada elemento procesado.
// El estado del while (stack y current) pasa a ser atributo del iterador.
    private class InOrderIterator implements Iterator<T> {

        private final Deque<Node> stack = new ArrayDeque<>();
        private Node current = root;

        @Override
        public boolean hasNext() {
            return !stack.isEmpty() || current != null;
        }

        @Override
        public T next() {
            if (!hasNext())
                throw new NoSuchElementException();

            // bajo todo a la izquierda apilando
            while (current != null) {
                stack.push(current);
                current = current.left;
            }

            Node elementToProcess = stack.pop();
            current = elementToProcess.right;
            return elementToProcess.data;
        }
    }

    // ---------- 8.1 cantidad de apariciones ----------
// Todas las copias de element estan sobre el camino de busqueda de element
// (izq <= nodo < der), asi que se recorre una sola rama, nunca el arbol entero.
    @Override
    public int getOcurrences(T element) {
        if (element == null)
            return 0;

        int count = 0;
        Node current = root;
        while (current != null) {
            int cmp = element.compareTo(current.data);
            if (cmp == 0) {
                count++;
                current = current.left;     // las otras copias solo pueden estar a la izquierda
            } else if (cmp < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return count;
    }

    // ---------- nodo interno ----------
    private class Node implements NodeTreeInterface<T> {

        private T data;
        private Node left;
        private Node right;

        Node(T data) {
            this.data = data;
        }

        // los repetidos van a la izquierda (<=)
        void insert(T myData) {
            if (myData.compareTo(data) <= 0) {
                if (left == null)
                    left = new Node(myData);
                else
                    left.insert(myData);
            } else {
                if (right == null)
                    right = new Node(myData);
                else
                    right.insert(myData);
            }
        }

        @Override
        public T getData() {
            return data;
        }

        @Override
        public NodeTreeInterface<T> getLeft() {
            return left;
        }

        @Override
        public NodeTreeInterface<T> getRight() {
            return right;
        }
    }
}
