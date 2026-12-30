package ar.edu.itba.eda.strings;

public class LevenshteinOptimizado {

    public static int distance(String s1, String s2) {
        // Nos aseguramos de que s2 sea el más corto,
        // así las filas que guardamos tienen tamaño min(n, m)
        if (s2.length() > s1.length()) {
            String temp = s1;
            s1 = s2;
            s2 = temp;
        }

        int n = s1.length();
        int m = s2.length();

        int[] filaAnterior = new int[m + 1];
        int[] filaActual = new int[m + 1];

        // caso base: transformar el string vacío en un prefijo de s2
        for (int j = 0; j <= m; j++) {
            filaAnterior[j] = j;
        }

        for (int i = 1; i <= n; i++) {
            filaActual[0] = i; // caso base: transformar un prefijo de s1 en el string vacío

            for (int j = 1; j <= m; j++) {
                int costoSustitucion = (s1.charAt(i - 1) == s2.charAt(j - 1)) ? 0 : 1;

                int sustitucion = filaAnterior[j - 1] + costoSustitucion;
                int borrado = filaAnterior[j] + 1;
                int insercion = filaActual[j - 1] + 1;

                filaActual[j] = Math.min(sustitucion, Math.min(borrado, insercion));
            }

            // la fila actual pasa a ser la "anterior" para la próxima iteración
            int[] temp = filaAnterior;
            filaAnterior = filaActual;
            filaActual = temp;
        }

        return filaAnterior[m];
    }

    public static double normalizedSimilarity(String s1, String s2) {
        int maxLength = Math.max(s1.length(), s2.length());

        if (maxLength == 0) {
            return 1.0;
        }

        int dist = distance(s1, s2);

        return 1.0 - ((double) dist / maxLength);
    }

}

/*
* Por qué esto da O(min(n,m)) de espacio
Antes: reservabas una matriz completa dp[n+1][m+1] → espacio O(n·m).
Ahora: solo reservás dos arrays de tamaño m+1 (donde m es la longitud del string más corto, gracias al swap inicial) → espacio O(m) = O(min(n,m)).
* */
