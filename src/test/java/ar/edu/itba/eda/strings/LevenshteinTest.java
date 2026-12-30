package ar.edu.itba.eda.strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LevenshteinTest {

    @Test
    void distanceBigDataBigdaaTest() {
        assertEquals(2, Levenshtein.distance("big data", "bigdaa"));
    }

    @Test
    void normalizedSimilarityBigDataBigdaaTest() {
        assertEquals(0.75, Levenshtein.normalizedSimilarity("big data", "bigdaa"));
    }

    @Test
    void distanceStringsIgualesTest() {
        assertEquals(0, Levenshtein.distance("hola", "hola"));
    }

    @Test
    void distanceStringVacioTest() {
        assertEquals(4, Levenshtein.distance("hola", ""));
    }

}
