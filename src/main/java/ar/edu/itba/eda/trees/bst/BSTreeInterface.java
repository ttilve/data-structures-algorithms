package ar.edu.itba.eda.trees.bst;

public interface BSTreeInterface<T extends Comparable<? super T>> extends Iterable<T> {

    enum Traversal { BYLEVELS, INORDER }

    void setTraversal(Traversal traversal);

    int getOcurrences(T element);

    void insert(T myData);

    void preOrder();

    void postOrder();

    void inOrder();

    NodeTreeInterface<T> getRoot();

    int getHeight();

    //Ej5
    boolean contains(T myData);

    T getMax();

    T getMin();

    void printByLevels();

    //ej6
    void delete(T myData);
}
