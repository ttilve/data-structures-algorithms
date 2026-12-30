package ar.edu.itba.eda.timer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MyTimerTest {

    @Test
    void toStringConDuracionConocida() {
        MyTimer timer = new MyTimer(10);
        timer.stop(10 + 93623040);

        assertEquals("(93623040 ms) 1 día 2 hs 0 min 23.040 s", timer.toString());
    }

    @Test
    void noSePuedeDetenerDosVeces() {
        MyTimer timer = new MyTimer(10);
        timer.stop(20);

        assertThrows(RuntimeException.class, () -> {
            timer.stop(30);
        });
    }

    @Test
    void noSePuedeDetenerConFinAnteriorAlInicio() {
        MyTimer timer = new MyTimer(100);

        assertThrows(RuntimeException.class, () -> {
            timer.stop(50);
        });
    }

    @Test
    void noSePuedeImprimirSinDetener() {
        MyTimer timer = new MyTimer(10);

        assertThrows(RuntimeException.class, timer::toString);
    }

    @Test
    void getDaysDevuelveElValorCorrecto() {
        MyTimer timer = new MyTimer(10);
        timer.stop(10 + 93623040);

        assertEquals(1, timer.getDays());
    }

    @Test
    void getHoursDevuelveElValorCorrecto() {
        MyTimer timer = new MyTimer(10);
        timer.stop(10 + 93623040);

        assertEquals(2, timer.getHours());
    }

    @Test
    void getMinutesDevuelveElValorCorrecto() {
        MyTimer timer = new MyTimer(10);
        timer.stop(10 + 93623040);

        assertEquals(0, timer.getMinutes());
    }

    @Test
    void getSecondsDevuelveElValorCorrecto() {
        MyTimer timer = new MyTimer(10);
        timer.stop(10 + 93623040);

        assertEquals(23, timer.getSeconds());
    }

    @Test
    void getMillisDevuelveElValorCorrecto() {
        MyTimer timer = new MyTimer(10);
        timer.stop(10 + 93623040);

        assertEquals(40, timer.getMillis());
    }

    @Test
    void getDurationMsDevuelveElValorCorrecto() {
        MyTimer timer = new MyTimer(10);
        timer.stop(10 + 93623040);

        assertEquals(93623040, timer.getElapsedTime());
    }

    @Test
    void mensajeDeExcepcionAlDetenerDosVeces() {
        MyTimer timer = new MyTimer(10);
        timer.stop(20);

        Throwable excepcion = assertThrows(RuntimeException.class, () -> {
            timer.stop(30);
        });

        assertEquals("El timer ya fue detenido.", excepcion.getMessage());
    }
}
