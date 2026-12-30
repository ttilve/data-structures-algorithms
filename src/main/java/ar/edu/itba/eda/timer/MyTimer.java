package ar.edu.itba.eda.timer;

public class MyTimer {

    private long start;
    private long end;
    private boolean stopped;

    public MyTimer() {
        start = System.currentTimeMillis();
        stopped = false;
    }

    public MyTimer(long inicio) {
        start = inicio;
        stopped = false;
    }

    public void stop() {
        finalizar(System.currentTimeMillis());
    }

    public void stop(long fin) {
        finalizar(fin);
    }

    public long getElapsedTime() {
        if (!stopped) {
            throw new RuntimeException("Debe llamar a stop() antes de consultar la duración.");
        }
        return end - start;
    }

    public long getDays() {
        return getElapsedTime() / 86400000;
    }

    public long getHours() {
        return (getElapsedTime() % 86400000) / 3600000;
    }

    public long getMinutes() {
        return (getElapsedTime() % 3600000) / 60000;
    }

    public long getSeconds() {
        return (getElapsedTime() % 60000) / 1000;
    }

    public long getMillis() {
        return getElapsedTime() % 1000;
    }

    private void finalizar(long fin) {
        if (stopped) {
            throw new RuntimeException("El timer ya fue detenido.");
        }

        if (fin < start) {
            throw new RuntimeException("Tiempo inválido.");
        }

        end = fin;
        stopped = true;
    }

    @Override
    public String toString() {
        long dias = getDays();
        return String.format("(%d ms) %d día%s %d hs %d min %d.%03d s",
                getElapsedTime(),
                dias,
                dias == 1 ? "" : "s",
                getHours(),
                getMinutes(),
                getSeconds(),
                getMillis());
    }
}
