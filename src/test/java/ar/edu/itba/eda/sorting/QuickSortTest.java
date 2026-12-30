package ar.edu.itba.eda.sorting;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class QuickSortTest {

    @Test
    void testArregloDesordenado() {
        int[] arr = {7, 2, 1, 6, 8, 5, 3, 4};
        int[] esperado = {1, 2, 3, 4, 5, 6, 7, 8};

        QuickSort.quicksort(arr, 0, arr.length - 1);

        assertArrayEquals(esperado, arr);
    }

    @Test
    void testArregloYaOrdenado() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] esperado = {1, 2, 3, 4, 5};

        QuickSort.quicksort(arr, 0, arr.length - 1);

        assertArrayEquals(esperado, arr);
    }

    @Test
    void testArregloOrdenInverso() {
        int[] arr = {5, 4, 3, 2, 1};
        int[] esperado = {1, 2, 3, 4, 5};

        QuickSort.quicksort(arr, 0, arr.length - 1);

        assertArrayEquals(esperado, arr);
    }

    @Test
    void testArregloConDuplicados() {
        int[] arr = {3, 1, 3, 2, 1, 3};
        int[] esperado = {1, 1, 2, 3, 3, 3};

        QuickSort.quicksort(arr, 0, arr.length - 1);

        assertArrayEquals(esperado, arr);
    }

    @Test
    void testArregloVacio() {
        int[] arr = {};
        int[] esperado = {};

        QuickSort.quicksort(arr, 0, arr.length - 1);

        assertArrayEquals(esperado, arr);
    }

    @Test
    void testArregloUnElemento() {
        int[] arr = {42};
        int[] esperado = {42};

        QuickSort.quicksort(arr, 0, arr.length - 1);

        assertArrayEquals(esperado, arr);
    }
}
