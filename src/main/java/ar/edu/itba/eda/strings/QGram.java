package ar.edu.itba.eda.strings;

import java.util.HashMap;
import java.util.Map;

public class QGram {

    private final int q;

    public QGram(int q) {
        this.q = q;
    }

    public Map<String, Integer> tokenize(String s) {
        String padded = pad(s);
        Map<String, Integer> tokens = new HashMap<>();

        for (int i = 0; i <= padded.length() - q; i++) {
            String fragmento = padded.substring(i, i + q);
            tokens.put(fragmento, tokens.getOrDefault(fragmento, 0) + 1);
        }

        return tokens;
    }

    public void printTokens(String s) {
        Map<String, Integer> tokens = tokenize(s);
        for (Map.Entry<String, Integer> entry : tokens.entrySet()) {
            System.out.println(entry.getKey() + "  " + entry.getValue());
        }
    }

    public double similarity(String s1, String s2) {
        Map<String, Integer> tokens1 = tokenize(s1);
        Map<String, Integer> tokens2 = tokenize(s2);

        int coincidencias = 0;
        int total1 = 0;
        int total2 = 0;

        for (int cantidad : tokens1.values()) {
            total1 += cantidad;
        }
        for (int cantidad : tokens2.values()) {
            total2 += cantidad;
        }

        for (Map.Entry<String, Integer> entry : tokens1.entrySet()) {
            String fragmento = entry.getKey();
            int cantidad1 = entry.getValue();
            int cantidad2 = tokens2.getOrDefault(fragmento, 0);
            coincidencias += Math.min(cantidad1, cantidad2);
        }

        int totalMaximo = Math.max(total1, total2);
        if (totalMaximo == 0) {
            return 1.0;
        }

        return (2.0 * coincidencias) / (total1 + total2);
    }

    private String pad(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q - 1; i++) {
            sb.append('#');
        }
        sb.append(s);
        for (int i = 0; i < q - 1; i++) {
            sb.append('#');
        }
        return sb.toString();
    }

}
