package ar.edu.itba.eda.strings.products;

public class ProductMatcherDemo {
    public static void main(String[] args) {
        SimilarityCalculator calculator = new SimilarityCalculator();

        BestMatch resultado = calculator.bestSimilarity("tender", "tenedor");
        System.out.println(resultado);
    }
}
