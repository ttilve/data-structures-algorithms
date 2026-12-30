package ar.edu.itba.eda.strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class SoundexTest {

    @Test
    void soundexRepresentation_threshold_Test() {
        Soundex soundex = new Soundex("threshold");
        assertEquals("T624", soundex.toString());
    }

    @Test
    void soundexRepresentation_hold_Test() {
        Soundex soundex = new Soundex("hold");
        assertEquals("H430", soundex.toString());
    }

    @Test
    void soundexRepresentation_phone_Test() {
        Soundex soundex = new Soundex("phone");
        assertEquals("P500", soundex.toString());
    }

    @Test
    void soundexRepresentation_foun_Test() {
        Soundex soundex = new Soundex("foun");
        assertEquals("F500", soundex.toString());
    }

    @Test
    void soundexEquivalenciaFonetica_brooklinBruqleen_Test() {
        Soundex soundex1 = new Soundex("brooklin");
        Soundex soundex2 = new Soundex("bruqleen");

        assertEquals(soundex1.toString(), soundex2.toString());
    }

    @Test
    void soundexEquivalenciaFonetica_brooklinBrooclean_Test() {
        Soundex soundex1 = new Soundex("brooklin");
        Soundex soundex2 = new Soundex("brooclean");

        assertEquals(soundex1.toString(), soundex2.toString());
    }

    @Test
    void soundexNoEquivalencia_brooklinClean_Test() {
        Soundex soundex1 = new Soundex("brooklin");
        Soundex soundex2 = new Soundex("clean");

        assertNotEquals(soundex1.toString(), soundex2.toString());
    }
}
