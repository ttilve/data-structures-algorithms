package ar.edu.itba.eda.strings.products;

import org.apache.commons.codec.language.Soundex;
import org.apache.commons.codec.language.Metaphone;
import org.apache.commons.text.similarity.LevenshteinDistance;
import info.debatty.java.stringsimilarity.QGram;

public class SimilarityCalculator {

    private final Soundex soundex = new Soundex();
    private final Metaphone metaphone = new Metaphone();
    private final LevenshteinDistance levenshtein = LevenshteinDistance.getDefaultInstance();
    private final QGram qgram = new QGram(3);

    public double soundexSimilarity(String s1, String s2) {
        try {
            int coincidencias = soundex.difference(s1, s2); // 0 a 4
            return coincidencias / 4.0;
        } catch (Exception e) {
            return 0.0;
        }
    }

    public double metaphoneSimilarity(String s1, String s2) {
        String enc1 = metaphone.metaphone(s1);
        String enc2 = metaphone.metaphone(s2);
        return normalizedLevenshtein(enc1, enc2);
    }

    public double levenshteinSimilarity(String s1, String s2) {
        return normalizedLevenshtein(s1, s2);
    }

    public double qgramSimilarity(String s1, String s2) {
        double dist = qgram.distance(s1, s2);

        int maxPosibleDistance = s1.length() + s2.length();
        if (maxPosibleDistance == 0) {
            return 1.0;
        }

        return 1.0 - (dist / maxPosibleDistance);
    }

    private double normalizedLevenshtein(String s1, String s2) {
        int maxLength = Math.max(s1.length(), s2.length());
        if (maxLength == 0) {
            return 1.0;
        }
        int dist = levenshtein.apply(s1, s2);
        return 1.0 - ((double) dist / maxLength);
    }

    public BestMatch bestSimilarity(String input, String product) {
        double sSound = soundexSimilarity(input, product);
        double sMeta = metaphoneSimilarity(input, product);
        double sLev = levenshteinSimilarity(input, product);
        double sQgram = qgramSimilarity(input, product);

        double mejor = sSound;
        String algoritmo = "Soundex";

        if (sMeta > mejor) {
            mejor = sMeta;
            algoritmo = "Metaphone";
        }
        if (sLev > mejor) {
            mejor = sLev;
            algoritmo = "Levenshtein";
        }
        if (sQgram > mejor) {
            mejor = sQgram;
            algoritmo = "QGram";
        }

        return new BestMatch(product, mejor, algoritmo);
    }

}
