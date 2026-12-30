package ar.edu.itba.eda.index;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IndexWithDuplicatesTest {

    private IndexService myIndex;

    @BeforeEach
    void setUp() {
        myIndex = new IndexWithDuplicates();
    }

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

    @Test
    void insertKeepsArraySortedAndAllowsDuplicates() {
        myIndex.insert(80); // [80]
        myIndex.insert(20); // [20, 80]
        myIndex.insert(80); // [20, 80, 80]

        assertTrue(myIndex.search(20));
        assertTrue(myIndex.search(80));
        assertEquals(2, myIndex.occurrences(80));
    }

    @Test
    void initializeWithNullThrowsAndKeepsPreviousState() {
        myIndex.insert(80);
        assertThrows(Exception.class, () -> myIndex.initialize(null));
        assertTrue(myIndex.search(80)); // el estado anterior se conserva
    }

    @Test
    void initializeSortsAndKeepsDuplicates() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        // índice: [30, 30, 50, 50, 80, 100, 100, 100]

        assertFalse(myIndex.search(20));
        assertTrue(myIndex.search(80));
        assertEquals(2, myIndex.occurrences(50));
    }

    @Test
    void deleteRemovesOnlyOneOccurrence() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        myIndex.delete(50);
        assertEquals(1, myIndex.occurrences(50));
    }

    @Test
    void deleteNonExistentKeyIsIgnored() {
        myIndex.initialize(new int[]{100, 50, 30});
        assertDoesNotThrow(() -> myIndex.delete(999));
        assertEquals(1, myIndex.occurrences(100));
        assertEquals(1, myIndex.occurrences(50));
        assertEquals(1, myIndex.occurrences(30));
    }

    @Test
    void insertGrowsBeyondInitialChunk() {
        for (int i = 0; i < 50; i++) {
            myIndex.insert(i);
        }
        for (int i = 0; i < 50; i++) {
            assertTrue(myIndex.search(i));
        }
    }

    @Test
    void getMaxAndGetMinOnEmptyIndexThrow() {
        assertThrows(RuntimeException.class, () -> myIndex.getMax());
        assertThrows(RuntimeException.class, () -> myIndex.getMin());
    }

    @Test
    void getMaxAndGetMinReturnExtremes() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertEquals(30, myIndex.getMin());
        assertEquals(100, myIndex.getMax());
    }

    @Test
    void sortedPrintDoesNotThrowOnEmptyOrLoadedIndex() {
        assertDoesNotThrow(() -> myIndex.sortedPrint());
        myIndex.initialize(new int[]{100, 50, 30});
        assertDoesNotThrow(() -> myIndex.sortedPrint());
    }

    @Test
    void rangeStrictOpenInterval() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertArrayEquals(new int[]{80}, myIndex.range(50, 100, false, false));
    }

    @Test
    void rangeLeftClosedRightOpen() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertArrayEquals(new int[]{50, 50, 80}, myIndex.range(50, 100, true, false));
    }

    @Test
    void rangeLeftOpenRightClosed() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertArrayEquals(new int[]{80, 100, 100, 100}, myIndex.range(50, 100, false, true));
    }

    @Test
    void rangeBothClosed() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertArrayEquals(new int[]{30, 30}, myIndex.range(30, 50, true, false));
    }

    @Test
    void rangeWithKeysNotPresentInIndex() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertArrayEquals(new int[]{50, 50, 80}, myIndex.range(45, 100, false, false));
    }

    @Test
    void rangeNoMatchesReturnsEmptyArray() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertArrayEquals(new int[]{}, myIndex.range(10, 20, false, false));
    }

    @Test
    void rangeWithInvertedKeysReturnsEmptyArray() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertArrayEquals(new int[]{}, myIndex.range(47, 45, false, false));
    }

    @Test
    void rangeOutOfBoundsReturnsEmptyArray() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertArrayEquals(new int[]{}, myIndex.range(120, 120, true, true));
    }

    @Test
    void rangeOnEmptyIndexReturnsEmptyArray() {
        assertArrayEquals(new int[]{}, myIndex.range(0, 100, true, true));
    }

    @Test
    void rangeSingleElementBoundary() {
        myIndex.initialize(new int[]{100, 50, 30, 50, 80, 100, 100, 30});
        assertArrayEquals(new int[]{80}, myIndex.range(80, 81, true, false));
        assertArrayEquals(new int[]{}, myIndex.range(80, 81, false, false));
    }
}
