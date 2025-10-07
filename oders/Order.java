package orders;
import products.Product;
import payments.PaymentMethod;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private String customerName;
    private List<Product> products;
    private PaymentMethod paymentMethod;
    
    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.products = new ArrayList<>();
    }
    
    public void addProduct(Product product) {
        products.add(product);
    }
    
    public double calculateTotal() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }
    
    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public void checkout() {
        if (products.isEmpty()) {
            System.out.println("Đơn hàng trống! Không thể thanh toán.");
            return;
        }
        
        if (paymentMethod == null) {
            System.out.println("Chưa chọn phương thức thanh toán!");
            return;
        }
        
        double totalAmount = calculateTotal();
        paymentMethod.pay(totalAmount, customerName);
    }
    
    public void displayOrderInfo() {
        System.out.println("=== THÔNG TIN ĐƠN HÀNG ===");
        System.out.println("Mã đơn hàng: " + orderId);
        System.out.println("Khách hàng: " + customerName);
        System.out.println("Danh sách sản phẩm:");
        
        for (int i = 0; i < products.size(); i++) {
            System.out.print((i + 1) + ". ");
            products.get(i).displayProductInfo();
        }
        
        System.out.println("Tổng tiền: " + calculateTotal());
        System.out.println("==========================");
    }
    
    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public List<Product> getProducts() { return products; }
}