package Method;

import Products.Product;

import java.util.Comparator;
import java.util.List;

public class PriceSort implements SortingMethod {
    @Override
    public void sort(List<Product> products) {
        System.out.println(" *** Ürünler fiyata göre sıralandı *** ");
        products.sort(Comparator.comparingInt(Product::price).reversed());
    }
}
