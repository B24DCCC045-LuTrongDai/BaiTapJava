package Product;

// Lớp sản phẩm điện tử
class ElectronicProduct extends Product {
    private String imei;
    private int warrantyMonths;
    
    public ElectronicProduct(String productId, String productName, double price, 
                           String imei, int warrantyMonths) {
        super(productId, productName, price, "Electronic");
        this.imei = imei;
        this.warrantyMonths = warrantyMonths;
    }
    
    @Override
    public void displayProductInfo() {
        System.out.println("Electronic Product - ID: " + productId + 
                          ", Name: " + productName + 
                          ", Price: " + price + 
                          ", IMEI: " + imei + 
                          ", Warranty: " + warrantyMonths + " months");
    }
    
    // Getter methods
    public String getImei() { return imei; }
    public int getWarrantyMonths() { return warrantyMonths; }
}
