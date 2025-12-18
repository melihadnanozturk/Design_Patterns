package Method;

import Products.Product;

import java.util.Comparator;
import java.util.List;

public class ScoreSort implements SortingMethod {
    @Override
    public void sort(List<Product> products) {
        System.out.println(" *** Ürünler puana göre sıralandı *** ");

        products.sort(Comparator.comparingInt(Product::score));

    }
}
