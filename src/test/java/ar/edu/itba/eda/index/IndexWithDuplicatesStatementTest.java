package ar.edu.itba.eda.index;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IndexWithDuplicatesStatementTest {

    private IndexService myIndex;

    @BeforeEach
    void setUp() {
        myIndex = new IndexWithDuplicates();
    }

    // ---------- Estado inicial (índice vacío) ----------

    @Test
    void occurrencesOnEmptyIndexReturnsZero() {
        assertEquals(0, myIndex.occurrences(10));
    }

    @Test
    void deleteOnEmptyIndexIsIgnored() {
        assertDoesNotThrow(() -> myIndex.delete(10));
    }

    @Test
    void searchOnEmptyIndexReturnsFalse() {
        assertFalse(myIndex.search(10));
    }

    // ---------- insert ----------

    @Test
    void insertGrowsIndexKeepingOrder() {
        myIndex.insert(80);
        assertTrue(myIndex.search(80));

        myIndex.insert(20);
        assertTrue(myIndex.search(20));
        assertTrue(myIndex.search(80));

        myIndex.insert(80); // duplicado
        assertEquals(2, myIndex.occurrences(80));
        assertEquals(1, myIndex.occurrences(20));
    }

    // ---------- initialize ----------

    @Test
    void initializeWithNullThrowsExceptionAndKeepsPreviousValues() {
        myIndex.insert(80);
        myIndex.insert(20);
        myIndex.insert(80);

        assertThrows(Exception.class, () -> myIndex.initialize(null));

        // los valores anteriores deben seguir intactos
        assertEquals(2, myIndex.occurrences(80));
    }

    @Test
    void initializeSortsAndAcceptsDuplicates() {
        myIndex.initialize(new int[] {100, 50, 30, 50, 80, 100, 100, 30});

        assertFalse(myIndex.search(20));
        assertTrue(myIndex.search(80));
        assertEquals(2, myIndex.occurrences(50));
        assertEquals(3, myIndex.occurrences(100));
        assertEquals(2, myIndex.occurrences(30));
    }

    @Test
    void initializeDiscardsPreviousValues() {
        myIndex.insert(999);
        myIndex.initialize(new int[] {1, 2, 3});

        assertFalse(myIndex.search(999));
        assertTrue(myIndex.search(1));
    }

    // ---------- delete ----------

    @Test
    void deleteRemovesOneOccurrence() {
        myIndex.initialize(new int[] {100, 50, 30, 50, 80, 100, 100, 30});

        assertEquals(2, myIndex.occurrences(50));
        myIndex.delete(50);
        assertEquals(1, myIndex.occurrences(50));
        assertTrue(myIndex.search(50)); // todavía queda uno
    }

    @Test
    void deleteLastOccurrenceMakesSearchFalse() {
        myIndex.insert(5);
        myIndex.delete(5);
        assertFalse(myIndex.search(5));
        assertEquals(0, myIndex.occurrences(5));
    }

    // ---------- escenario completo del enunciado ----------

    @Test
    void fullScenarioFromStatement() {
        assertEquals(0, myIndex.occurrences(10));
        assertDoesNotThrow(() -> myIndex.delete(10));
        assertFalse(myIndex.search(10));

        myIndex.insert(80); // [80]
        myIndex.insert(20); // [20, 80]
        myIndex.insert(80); // [20, 80, 80]

        assertThrows(Exception.class, () -> myIndex.initialize(null));
        assertEquals(2, myIndex.occurrences(80));

        myIndex.initialize(new int[] {100, 50, 30, 50, 80, 100, 100, 30});
        // índice: [30, 30, 50, 50, 80, 100, 100, 100]

        assertFalse(myIndex.search(20));
        assertTrue(myIndex.search(80));
        assertEquals(2, myIndex.occurrences(50));

        myIndex.delete(50);
        assertEquals(1, myIndex.occurrences(50));
    }
}
