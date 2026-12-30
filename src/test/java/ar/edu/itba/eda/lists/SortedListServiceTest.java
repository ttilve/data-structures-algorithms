package ar.edu.itba.eda.lists;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Clase abstracta: no depende de ninguna implementación concreta.
// Cada implementación de SortedListService (ej. SortedLinkedList en el
// Ejercicio 2, SortedLinkedListWithHeader en el Ejercicio 5) va a tener
// su propia subclase que solo implementa factory().
public abstract class SortedListServiceTest {

    private SortedListService<Integer> list;

    // Cada subclase concreta decide qué implementación testear.
    protected abstract SortedListService<Integer> factory();

    @BeforeEach
    void setUp() {
        list = factory();
    }

    // ---------- insert ----------

    @Test
    void insertNullThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> list.insert(null));
    }

    @Test
    void insertIntoEmptyListReturnsTrue() {
        assertTrue(list.insert(10));
        assertEquals(1, list.size());
    }

    @Test
    void insertAtBeginning() {
        list.insert(10);
        list.insert(20);
        assertTrue(list.insert(5));
        assertEquals(5, list.getMin());
    }

    @Test
    void insertAtEnd() {
        list.insert(10);
        list.insert(20);
        assertTrue(list.insert(30));
        assertEquals(30, list.getMax());
    }

    @Test
    void insertInTheMiddle() {
        list.insert(10);
        list.insert(30);
        assertTrue(list.insert(20));
        assertTrue(list.find(20));
    }

    @Test
    void insertDuplicateReturnsFalseAndDoesNotDuplicate() {
        list.insert(10);
        assertFalse(list.insert(10));
        assertEquals(1, list.size());
    }

    @Test
    void multipleInsertsKeepAscendingOrder() {
        int[] valores = {50, 10, 40, 20, 30};
        for (int v : valores) list.insert(v);

        assertEquals(5, list.size());
        assertEquals(10, list.getMin());
        assertEquals(50, list.getMax());
        for (int v : valores) assertTrue(list.find(v));
    }

    // ---------- find ----------

    @Test
    void findOnEmptyListReturnsFalse() {
        assertFalse(list.find(1));
    }

    @Test
    void findNullNeverThrowsAndReturnsFalse() {
        assertDoesNotThrow(() -> list.find(null));
        assertFalse(list.find(null));
    }

    @Test
    void findExistingElements() {
        list.insert(10);
        list.insert(20);
        list.insert(30);

        assertTrue(list.find(10));
        assertTrue(list.find(20));
        assertTrue(list.find(30));
    }

    @Test
    void findNonExistingElementReturnsFalse() {
        list.insert(10);
        list.insert(30);
        assertFalse(list.find(20));
    }

    // ---------- remove ----------

    @Test
    void removeOnEmptyListReturnsFalse() {
        assertFalse(list.remove(1));
    }

    @Test
    void removeNullNeverThrowsAndReturnsFalse() {
        list.insert(10);
        assertDoesNotThrow(() -> list.remove(null));
        assertFalse(list.remove(null));
    }

    @Test
    void removeOnlyElementLeavesListEmpty() {
        list.insert(10);
        assertTrue(list.remove(10));
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void removeFirstElement() {
        list.insert(10);
        list.insert(20);
        list.insert(30);
        assertTrue(list.remove(10));
        assertFalse(list.find(10));
        assertEquals(20, list.getMin());
    }

    @Test
    void removeMiddleElement() {
        list.insert(10);
        list.insert(20);
        list.insert(30);
        assertTrue(list.remove(20));
        assertFalse(list.find(20));
        assertEquals(2, list.size());
    }

    @Test
    void removeLastElement() {
        list.insert(10);
        list.insert(20);
        list.insert(30);
        assertTrue(list.remove(30));
        assertFalse(list.find(30));
        assertEquals(20, list.getMax());
    }

    @Test
    void removeNonExistingElementReturnsFalse() {
        list.insert(10);
        list.insert(30);
        assertFalse(list.remove(20));
        assertEquals(2, list.size());
    }

    @Test
    void removeSameElementTwiceSecondTimeReturnsFalse() {
        list.insert(10);
        assertTrue(list.remove(10));
        assertFalse(list.remove(10));
    }

    // ---------- isEmpty ----------

    @Test
    void isEmptyOnNewListIsTrue() {
        assertTrue(list.isEmpty());
    }

    @Test
    void isEmptyFalseAfterInsert() {
        list.insert(1);
        assertFalse(list.isEmpty());
    }

    @Test
    void isEmptyTrueAfterRemovingAllElements() {
        list.insert(1);
        list.insert(2);
        list.remove(1);
        list.remove(2);
        assertTrue(list.isEmpty());
    }

    // ---------- size ----------

    @Test
    void sizeOnEmptyListIsZero() {
        assertEquals(0, list.size());
    }

    @Test
    void sizeGrowsWithInserts() {
        list.insert(1);
        list.insert(2);
        list.insert(3);
        assertEquals(3, list.size());
    }

    @Test
    void sizeUnchangedOnDuplicateInsert() {
        list.insert(1);
        list.insert(1);
        assertEquals(1, list.size());
    }

    @Test
    void sizeShrinksWithRemove() {
        list.insert(1);
        list.insert(2);
        list.remove(1);
        assertEquals(1, list.size());
    }

    // ---------- getMin / getMax ----------

    @Test
    void getMinOnEmptyListReturnsNull() {
        assertNull(list.getMin());
    }

    @Test
    void getMaxOnEmptyListReturnsNull() {
        assertNull(list.getMax());
    }

    @Test
    void getMinAndMaxWithSingleElement() {
        list.insert(42);
        assertEquals(42, list.getMin());
        assertEquals(42, list.getMax());
    }

    @Test
    void getMinAndMaxWithMultipleElements() {
        list.insert(20);
        list.insert(5);
        list.insert(35);
        list.insert(15);

        assertEquals(5, list.getMin());
        assertEquals(35, list.getMax());
    }

    @Test
    void getMinUpdatesAfterRemovingCurrentMin() {
        list.insert(5);
        list.insert(10);
        list.remove(5);
        assertEquals(10, list.getMin());
    }

    @Test
    void getMaxUpdatesAfterRemovingCurrentMax() {
        list.insert(5);
        list.insert(10);
        list.remove(10);
        assertEquals(5, list.getMax());
    }
}
