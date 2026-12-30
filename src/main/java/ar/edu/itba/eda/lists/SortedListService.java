package ar.edu.itba.eda.lists;

public interface SortedListService<T extends Comparable<? super T>> {
    boolean insert(T data);
    boolean find(T data);
    boolean remove(T data);
    boolean isEmpty();
    int size();
    T getMin();
    T getMax();
    void dump();
}
