package Product;
// Lớp cơ sở Product
abstract class Product {
    protected String productId;
    protected String productName;
    protected double price;
    protected String productType;
    
    public Product(String productId, String productName, double price, String productType) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.productType = productType;
    }
    
    // Getter methods
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getPrice() { return price; }
    public String getProductType() { return productType; }
    
    public abstract void displayProductInfo();
}
