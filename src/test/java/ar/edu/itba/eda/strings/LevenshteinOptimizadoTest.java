package ar.edu.itba.eda.strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LevenshteinOptimizadoTest {

    @Test
    void distanceBigDataBigdaaTest() {
        assertEquals(2, LevenshteinOptimizado.distance("big data", "bigdaa"));
    }

    @Test
    void normalizedSimilarityBigDataBigdaaTest() {
        assertEquals(0.75, LevenshteinOptimizado.normalizedSimilarity("big data", "bigdaa"));
    }

    @Test
    void distanceStringsIgualesTest() {
        assertEquals(0, LevenshteinOptimizado.distance("hola", "hola"));
    }

    @Test
    void distanceStringVacioTest() {
        assertEquals(4, LevenshteinOptimizado.distance("hola", ""));
    }

}
