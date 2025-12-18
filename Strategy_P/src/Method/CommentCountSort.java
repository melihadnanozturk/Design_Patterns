package Method;

import Products.Product;

import java.util.Comparator;
import java.util.List;

public class CommentCountSort implements SortingMethod {

    @Override
    public void sort(List<Product> products) {
        System.out.println(" *** Ürünler yorum sayısına göre sıralandı  *** ");

        products.sort(Comparator.comparingInt(Product::commentCount));
    }
}
