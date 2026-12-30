package ar.edu.itba.eda.strings;

public class Levenshtein {

    public static int distance(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        int[][] dp = new int[n + 1][m + 1];

        // casos base: transformar el string vacío en un prefijo cuesta "longitud" operaciones
        for (int i = 0; i <= n; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= m; j++) {
            dp[0][j] = j;
        }

        // llenamos la matriz con la recurrencia
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                int costoSustitucion = (s1.charAt(i - 1) == s2.charAt(j - 1)) ? 0 : 1;

                int sustitucion = dp[i - 1][j - 1] + costoSustitucion;
                int borrado = dp[i - 1][j] + 1;
                int insercion = dp[i][j - 1] + 1;

                dp[i][j] = Math.min(sustitucion, Math.min(borrado, insercion));
            }
        }

        return dp[n][m];
    }

    public static double normalizedSimilarity(String s1, String s2) {
        int maxLength = Math.max(s1.length(), s2.length());

        if (maxLength == 0) {
            return 1.0; // ambos strings vacíos: son idénticos
        }

        int dist = distance(s1, s2);

        return 1.0 - ((double) dist / maxLength);
    }

}
