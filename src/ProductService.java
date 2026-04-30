import java.util.ArrayList;
import java.util.List;

public class ProductService {
    private List<Product> products;

    public ProductService() {
        products = new ArrayList<>();
        initializeProducts();
    }

    private void initializeProducts() {
        products.add(new Product(1, "カフェラテ", 520, 10));
        products.add(new Product(2, "アメリカーノ", 450, 12));
        products.add(new Product(3, "抹茶ラテ", 580, 8));
        products.add(new Product(4, "チーズケーキ", 680, 6));
        products.add(new Product(5, "クロワッサン", 360, 10));
    }

    public void showProducts() {
        System.out.println();
        System.out.println("=== 商品一覧 ===");

        for (Product product : products) {
            product.display();
        }
    }

    public Product findProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }

        return null;
    }
}
