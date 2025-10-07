package Product;

// Lớp sản phẩm thực phẩm
class FoodProduct extends Product {
    private String expiryDate;
    
    public FoodProduct(String productId, String productName, double price, String expiryDate) {
        super(productId, productName, price, "Food");
        this.expiryDate = expiryDate;
    }
    
    @Override
    public void displayProductInfo() {
        System.out.println("Food Product - ID: " + productId + 
                          ", Name: " + productName + 
                          ", Price: " + price + 
                          ", Expiry Date: " + expiryDate);
    }
    
    // Getter methods
    public String getExpiryDate() { return expiryDate; }
}