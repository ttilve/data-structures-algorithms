package ar.edu.itba.eda.strings.products;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InputNormalizerTest {

    @Test
    void espaciosMultiplesYMayusculas() {
        assertEquals("porta rollo", InputNormalizer.normalize("    porta   roLLo"));
    }

    @Test
    void tilde() {
        assertEquals("tender", InputNormalizer.normalize("ténder"));
    }

    @Test
    void yaNormalizado() {
        assertEquals("seca plato", InputNormalizer.normalize("seca plato"));
    }

    @Test
    void enie() {
        assertEquals("nino", InputNormalizer.normalize("Niño"));
    }

}
