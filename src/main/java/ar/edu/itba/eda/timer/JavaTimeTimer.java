package ar.edu.itba.eda.timer;

import java.time.Duration;
import java.time.Instant;

public class JavaTimeTimer {

    private Instant start;
    private Instant end;
    private boolean stopped;

    public JavaTimeTimer() {
        start = Instant.now();
        stopped = false;
    }

    public JavaTimeTimer(long inicio) {
        start = Instant.ofEpochMilli(inicio);
        stopped = false;
    }

    public void stop() {
        finalizar(Instant.now());
    }

    public void stop(long fin) {
        finalizar(Instant.ofEpochMilli(fin));
    }

    private void finalizar(Instant fin) {
        if (stopped) {
            throw new RuntimeException("El timer ya fue detenido.");
        }

        if (fin.isBefore(start)) {
            throw new RuntimeException("Tiempo inválido.");
        }

        end = fin;
        stopped = true;
    }

    @Override
    public String toString() {
        if (!stopped) {
            throw new RuntimeException("Debe llamar a stop() antes de imprimir el timer.");
        }

        Duration duracion = Duration.between(start, end);
        long duracionMs = duracion.toMillis();

        long dias = duracion.toDays();
        int horas = duracion.toHoursPart();
        int minutos = duracion.toMinutesPart();
        int segundosEnteros = duracion.toSecondsPart();
        int millisFraccion = duracion.toMillisPart();

        double segundos = segundosEnteros + millisFraccion / 1000.0;

        return String.format("(%d ms) %d día%s %d hs %d min %.3f s",
                duracionMs,
                dias,
                dias == 1 ? "" : "s",
                horas,
                minutos,
                segundos);
    }
}
