package ar.edu.itba.eda.strings.products;

public class InputNormalizer {

    public static String normalize(String input) {
        String result = input.trim();

        result = result.toLowerCase();

        result = result
                .replace('á', 'a')
                .replace('é', 'e')
                .replace('í', 'i')
                .replace('ó', 'o')
                .replace('ú', 'u')
                .replace('ñ', 'n');

        result = result.replaceAll("\\s+", " ");

        return result;
    }

}
