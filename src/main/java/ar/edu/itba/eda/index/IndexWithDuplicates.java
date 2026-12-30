package ar.edu.itba.eda.index;

import java.util.Arrays;

public class IndexWithDuplicates implements IndexService {

    private static final int CHUNK_SIZE = 10;

    private int[] elements;
    private int size; // cantidad de elementos realmente usados (size <= elements.length)

    public IndexWithDuplicates() {
        elements = new int[0];
        size = 0;
    }

    @Override
    public void initialize(int[] elements) {
        if (elements == null) {
            throw new IllegalArgumentException("elements no puede ser null");
        }
        int[] copy = Arrays.copyOf(elements, elements.length);
        Arrays.sort(copy);

        this.size = copy.length;
        this.elements = new int[capacityFor(size)];
        System.arraycopy(copy, 0, this.elements, 0, size);
    }

    @Override
    public boolean search(int key) {
        return indexOfFirst(key) != -1;
    }

    @Override
    public void insert(int key) {
        ensureCapacityForInsert();
        int pos = upperBound(key); // inserta después de los iguales existentes
        System.arraycopy(elements, pos, elements, pos + 1, size - pos);
        elements[pos] = key;
        size++;
    }

    @Override
    public void delete(int key) {
        int pos = indexOfFirst(key);
        if (pos == -1) {
            return; // no está, se ignora
        }
        System.arraycopy(elements, pos + 1, elements, pos, size - pos - 1);
        size--;
        shrinkIfNeeded();
    }

    @Override
    public int occurrences(int key) {
        int from = lowerBound(key);
        int to = upperBound(key);
        return to - from;
    }

    @Override
    public int[] range(int leftKey, int rightKey, boolean leftIncluded, boolean rightIncluded) {
        if (leftKey > rightKey) {
            return new int[0];
        }

        int from = leftIncluded ? lowerBound(leftKey) : upperBound(leftKey);
        int to = rightIncluded ? upperBound(rightKey) : lowerBound(rightKey);

        if (to <= from) {
            return new int[0];
        }
        return Arrays.copyOfRange(elements, from, to);
    }

    @Override
    public void sortedPrint() {
        for (int i = 0; i < size; i++) {
            System.out.println(elements[i]);
        }
    }

    @Override
    public int getMax() {
        if (size == 0) {
            throw new RuntimeException("El índice está vacío");
        }
        return elements[size - 1];
    }

    @Override
    public int getMin() {
        if (size == 0) {
            throw new RuntimeException("El índice está vacío");
        }
        return elements[0];
    }

    // ---------- helpers ----------

    // primer índice cuyo valor es >= key (o size si no hay ninguno)
    private int lowerBound(int key) {
        int lo = 0, hi = size;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (elements[mid] < key) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    // primer índice cuyo valor es > key (o size si no hay ninguno)
    private int upperBound(int key) {
        int lo = 0, hi = size;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (elements[mid] <= key) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    // índice de una ocurrencia de key, o -1 si no está. O(log2 N)
    private int indexOfFirst(int key) {
        int pos = lowerBound(key);
        if (pos < size && elements[pos] == key) {
            return pos;
        }
        return -1;
    }

    private int capacityFor(int requiredSize) {
        if (requiredSize == 0) {
            return 0;
        }
        int chunks = (requiredSize + CHUNK_SIZE - 1) / CHUNK_SIZE;
        return chunks * CHUNK_SIZE;
    }

    private void ensureCapacityForInsert() {
        if (size == elements.length) {
            int newCapacity = elements.length + CHUNK_SIZE;
            elements = Arrays.copyOf(elements, newCapacity);
        }
    }

    private void shrinkIfNeeded() {
        int idealCapacity = capacityFor(size);
        // solo achica si liberamos un chunk entero de sobra, para evitar
        // resize/insert oscilando en el límite
        if (elements.length - idealCapacity >= CHUNK_SIZE) {
            elements = Arrays.copyOf(elements, idealCapacity);
        }
    }
}
