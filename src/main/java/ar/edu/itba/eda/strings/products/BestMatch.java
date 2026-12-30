package ar.edu.itba.eda.strings.products;

public class BestMatch {

    private final String product;
    private final double similarity;
    private final String algorithm;

    public BestMatch(String product, double similarity, String algorithm) {
        this.product = product;
        this.similarity = similarity;
        this.algorithm = algorithm;
    }

    public String getProduct() {
        return product;
    }

    public double getSimilarity() {
        return similarity;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    @Override
    public String toString() {
        return String.format("%s (similitud: %.2f, algoritmo: %s)", product, similarity, algorithm);
    }

}
