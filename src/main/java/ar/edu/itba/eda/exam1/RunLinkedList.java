package ar.edu.itba.eda.exam1;

public class RunLinkedList<T> {

    private Node first;
    private Node last;
    private int size;

    // Construye una lista vacía.

    public RunLinkedList() {
        first = null;
        last = null;
        size = 0;
    }

    public int extractRuns(
            int minLength,
            RunLinkedList<T> extractedRuns) {

        // validaciones
        if (minLength < 2) {
            throw new IllegalArgumentException("minLength debe ser >= 2");
        }
        if (extractedRuns == null) {
            throw new IllegalArgumentException("extractedRuns no puede ser null");
        }
        if (extractedRuns == this) {
            throw new IllegalArgumentException("extractedRuns no puede ser la lista receptora");
        }
        if (extractedRuns.size != 0 || extractedRuns.first != null) {
            throw new IllegalArgumentException("extractedRuns debe estar vacia");
        }

        Node keptFirst = null;
        Node keptLast = null;
        int keptSize = 0;
        int movedRuns = 0;

        Node runStart = first;

        //
        while (runStart != null) {

            Node runEnd = runStart;
            int runLength = 1;
            while (runEnd.next != null && runEnd.next.data.equals(runStart.data)) {
                runEnd = runEnd.next;
                runLength++;
            }

            Node nextRunStart = runEnd.next;
            runEnd.next = null;

            if (runLength >= minLength) {
                if (extractedRuns.last == null) {
                    extractedRuns.first = runStart;
                } else {
                    extractedRuns.last.next = runStart;
                }
                extractedRuns.last = runEnd;
                extractedRuns.size += runLength;
                movedRuns++;
            } else {
                if (keptLast == null) {
                    keptFirst = runStart;
                } else {
                    keptLast.next = runStart;
                }
                keptLast = runEnd;
                keptSize += runLength;
            }

            runStart = nextRunStart;
        }

        first = keptFirst;
        last = keptLast;
        size = keptSize;

        return movedRuns;
    }

    //INICIALIZA LA LISTA, PARA HACER PRUEBAS
    public RunLinkedList(T[] initialValues) {

        this();

        if (initialValues == null) {
            throw new IllegalArgumentException(
                    "initialValues no puede ser null");
        }

        for (T value : initialValues) {

            if (value == null) {
                throw new IllegalArgumentException(
                        "La lista no admite valores null");
            }

            Node newNode = new Node(value);

            if (first == null) {
                first = newNode;
                last = newNode;
            } else {
                last.next = newNode;
                last = newNode;
            }

            size++;
        }
    }

    //MUESTRA LA LISTA, PARA HACER PRUEBAS
    @Override
    public String toString() {

        StringBuilder result = new StringBuilder("[");
        Node current = first;

        while (current != null) {

            result.append(current.data);

            if (current.next != null) {
                result.append(", ");
            }

            current = current.next;
        }

        result.append("]");
        return result.toString();
    }

    public static void main(String[] args) {

        runCase("A",new Integer[]{ 4, 4, 7, 2, 2, 2, 9, 9, 1},2);

        runCase("B",new Integer[]{5, 5, 5, 8, 3, 3, 1 },3);

        runCase("C",new Integer[]{1, 2, 3, 4 },2);

        runCase("D",new Integer[]{ 6, 6, 7, 7, 7},2);
    }

    private static void runCase(
            String caseName,
            Integer[] values,
            int minLength) {

        RunLinkedList<Integer> list = new RunLinkedList<>(values);

        RunLinkedList<Integer> extractedRuns = new RunLinkedList<>();

        int result = list.extractRuns(minLength, extractedRuns);

        System.out.println("Caso " + caseName);
        System.out.println("Longitud minima: " + minLength);
        System.out.println("Cantidad de rachas extraídas: " + result);
        System.out.println("Rachas extraídas: " + extractedRuns);
        System.out.println("Lista receptora remanente: " + list);

        System.out.println();
    }

    private final class Node {

        private final T data;
        private Node next;

        private Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
}
