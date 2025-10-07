package orders;
import products.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private List<Product> products;
    
    public ProductManager() {
        this.products = new ArrayList<>();
    }
    
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Đã thêm sản phẩm: " + product.getProductName());
    }
    
    public void displayAllProducts() {
        System.out.println("=== DANH SÁCH SẢN PHẨM ===");
        for (int i = 0; i < products.size(); i++) {
            System.out.print((i + 1) + ". ");
            products.get(i).displayProductInfo();
        }
        System.out.println("===========================");
    }
    
    public Product findProductById(String productId) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                return product;
            }
        }
        return null;
    }
    
    public List<Product> getProducts() { return products; }
}