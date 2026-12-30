package ar.edu.itba.eda.exam1;

import java.util.Arrays;

public class IndexWithDuplicates {

    final static private int chunksize= 5;

    private int[] indexedData;
    private int cantElems;

    public void initialize(int[] unsortedElements) {
        // si hay problemas, sigue la anterior
        if (unsortedElements == null)
            throw new RuntimeException("Problem: null data collection");

        // bla bla bla
        // por ahora, usemos lo que esta en Java...
        indexedData= unsortedElements;
        Arrays.sort(indexedData);
        cantElems= indexedData.length;

    }

    //COMPLETAR
    public int[] intersectionRange(
            IndexWithDuplicates other,
            int leftKey,
            int rightKey,
            boolean leftIncluded,
            boolean rightIncluded) {

        // validaciones
        if (other == null)
            throw new IllegalArgumentException("other no puede ser null");
        if (leftKey > rightKey)
            throw new IllegalArgumentException("leftKey no puede ser mayor que rightKey");

        //
        int from1, to1, from2, to2;

        if (leftIncluded) {
            from1 = this.lowerBound(leftKey);
            from2 = other.lowerBound(leftKey);
        } else {
            from1 = this.upperBound(leftKey);
            from2 = other.upperBound(leftKey);
        }

        if (rightIncluded) {
            to1 = this.upperBound(rightKey);
            to2 = other.upperBound(rightKey);
        } else {
            to1 = this.lowerBound(rightKey);
            to2 = other.lowerBound(rightKey);
        }

        // 1ra pasada cuento cuantos  elementos tiene la interseccion
        int count = 0;
        int i = from1, j = from2;
        while (i < to1 && j < to2) {
            if (this.indexedData[i] < other.indexedData[j])
                i++;
            else if (this.indexedData[i] > other.indexedData[j])
                j++;
            else {
                count++;
                i++;
                j++;
            }
        }

        // array con el tamaño exacto
        int[] result = new int[count];

        // 2da pasada lleno el resultado
        int k = 0;
        i = from1;
        j = from2;
        while (i < to1 && j < to2) {
            if (this.indexedData[i] < other.indexedData[j])
                i++;
            else if (this.indexedData[i] > other.indexedData[j])
                j++;
            else {
                result[k++] = this.indexedData[i];
                i++;
                j++;
            }
        }

        return result;
    }

    // primera posicion cuyo valor es >= key
    private int lowerBound(int key) {
        int lo = 0, hi = cantElems;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (indexedData[mid] < key)
                lo = mid + 1;
            else
                hi = mid;
        }
        return lo;
    }

    // primera posicion cuyo valor es > key
    private int upperBound(int key) {
        int lo = 0, hi = cantElems;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (indexedData[mid] <= key)
                lo = mid + 1;
            else
                hi = mid;
        }
        return lo;
    }

    public static void main(String[] args) {

        // Casos A y B
        IndexWithDuplicates index1 = new IndexWithDuplicates();

        index1.initialize(new int[]{1, 2, 2, 2, 4, 6, 8});

        IndexWithDuplicates index2 = new IndexWithDuplicates();

        index2.initialize(new int[]{2, 2, 3, 4, 4, 6, 9});

        int[] resultA = index1.intersectionRange(
                            index2,
                            2,
                            6,
                            true,
                            true
                    );

        System.out.println("Caso A: " + Arrays.toString(resultA));
        // Esperado: [2, 2, 4, 6]

        int[] resultB = index1.intersectionRange(
                            index2,
                            2,
                            6,
                            false,
                            false
                    );

        System.out.println("Caso B: " + Arrays.toString(resultB));
        // Esperado: [4]

        // Caso C
        IndexWithDuplicates index1C = new IndexWithDuplicates();

        index1C.initialize(new int[]{1, 1, 3, 5});

        IndexWithDuplicates index2C = new IndexWithDuplicates();

        index2C.initialize(new int[]{1, 2, 3, 3, 5});

        int[] resultC = index1C.intersectionRange(
                            index2C,
                            1,
                            3,
                            true,
                            false
                    );

        System.out.println("Caso C: " + Arrays.toString(resultC));
        // Esperado: [1]

        // Caso D
        IndexWithDuplicates index1D = new IndexWithDuplicates();

        index1D.initialize(new int[]{1, 2, 3});

        IndexWithDuplicates index2D = new IndexWithDuplicates();

        index2D.initialize(new int[]{4, 5, 6});

        int[] resultD = index1D.intersectionRange(
                            index2D,
                            1,
                            6,
                            true,
                            true
                    );

        System.out.println("Caso D: " + Arrays.toString(resultD));
        // Esperado: []

        // Caso E
        IndexWithDuplicates index1e = new IndexWithDuplicates();

        index1e.initialize(new int[]{1, 2, 2, 2, 8, 8, 8, 9, 9, 10});

        IndexWithDuplicates index2e = new IndexWithDuplicates();

        index2e.initialize(new int[]{4, 5, 6, 6, 8, 8, 8, 8, 8, 9});

        int[] resulte = index1e.intersectionRange(
                index2e,
                -20,
                9,
                true,
                true
        );

        System.out.println("Caso E: " + Arrays.toString(resulte));
        // Esperado: [8, 8, 8, 9]
    }

}
