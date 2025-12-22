import Method.CommentCountSort;
import Method.PriceSort;
import Method.ScoreSort;
import Method.SortingMethod;
import Products.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Strategy {

    void main() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ürünler hangi parametreye göre sıralayalım");
        System.out.println("1 : Fiyat \n2 : Yorum sayısı \n3: Puan");
        System.out.println("Lütfen yukarıdan bir seçenek seç");
        String isim = scanner.nextLine();

        SortingMethod priceSort = null;

        switch (isim) {
            case "1":
                priceSort = new PriceSort();
                break;
            case "2":
                priceSort = new CommentCountSort();
                break;
            case "3":
                priceSort = new ScoreSort();
                break;
        }

        ProductQueryService queryService = new ProductQueryService(createProducts(), priceSort);
        queryService.getSortedProducts().forEach(System.out::println);

    }

    public List<Product> createProducts() {
        return new ArrayList<>(List.of(
                new Product(100, 5, 7),
                new Product(150, 3, 99),
                new Product(200, 5, 0),
                new Product(155, 5, 98),
                new Product(99, 2, 55)));
    }
}
