import Method.SortingMethod;
import Products.Product;

import java.util.List;

public class ProductQueryService {

    private List<Product> products;
    private final SortingMethod sortingMethod;

    ProductQueryService(List<Product> products, SortingMethod sortingMethod) {
        this.products = products;
        this.sortingMethod = sortingMethod;
    }

    public List<Product> getSortedProducts() {
        sortingMethod.sort(products);
        return products;
    }
}
