package ar.edu.itba.eda.timer;

import org.joda.time.Instant;
import org.joda.time.Period;
import org.joda.time.PeriodType;

public class JodaTimer {

    private Instant start;
    private Instant end;
    private boolean stopped;

    public JodaTimer() {
        start = new Instant();
        stopped = false;
    }

    public JodaTimer(long inicio) {
        start = new Instant(inicio);
        stopped = false;
    }

    public void stop() {
        finalizar(new Instant());
    }

    public void stop(long fin) {
        finalizar(new Instant(fin));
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

        long duracionMs = end.getMillis() - start.getMillis();
        Period periodo = new Period(start, end, PeriodType.dayTime());

        double segundos = periodo.getSeconds() + periodo.getMillis() / 1000.0;

        return String.format("(%d ms) %d día%s %d hs %d min %.3f s",
                duracionMs,
                periodo.getDays(),
                periodo.getDays() == 1 ? "" : "s",
                periodo.getHours(),
                periodo.getMinutes(),
                segundos);
    }
}
