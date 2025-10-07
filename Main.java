import products.ElectronicProduct;
import products.FoodProduct;
import payments.CashPayment;
import payments.CreditCardPayment;
import payments.MomoPayment;
import payments.BankTransferPayment;
import orders.Order;
import orders.ProductManager;

public class Main {
    public static void main(String[] args) {
        // Khởi tạo quản lý sản phẩm
        ProductManager productManager = new ProductManager();
        
        // Thêm các sản phẩm mẫu
        productManager.addProduct(new ElectronicProduct("ELEC001", "iPhone 15", 25000000, "123456789012345", 12));
        productManager.addProduct(new ElectronicProduct("ELEC002", "Samsung Galaxy", 18000000, "987654321098765", 18));
        productManager.addProduct(new FoodProduct("FOOD001", "Bánh quy", 25000, "2024-12-31"));
        productManager.addProduct(new FoodProduct("FOOD002", "Sữa tươi", 15000, "2024-06-30"));
        
        // Hiển thị danh sách sản phẩm
        productManager.displayAllProducts();
        
        // Tạo đơn hàng 1 - Thanh toán tiền mặt
        System.out.println("\n--- TẠO ĐƠN HÀNG 1 ---");
        Order order1 = new Order("ORDER001", "Nguyễn Văn A");
        order1.addProduct(productManager.findProductById("ELEC001"));
        order1.addProduct(productManager.findProductById("FOOD001"));
        order1.setPaymentMethod(new CashPayment());
        order1.displayOrderInfo();
        order1.checkout();
        
        // Tạo đơn hàng 2 - Thanh toán thẻ tín dụng
        System.out.println("\n--- TẠO ĐƠN HÀNG 2 ---");
        Order order2 = new Order("ORDER002", "Nguyễn Văn B");
        order2.addProduct(productManager.findProductById("ELEC002"));
        order2.addProduct(productManager.findProductById("FOOD002"));
        order2.setPaymentMethod(new CreditCardPayment());
        order2.displayOrderInfo();
        order2.checkout();
        
        // Tạo đơn hàng 3 - Thanh toán Momo
        System.out.println("\n--- TẠO ĐƠN HÀNG 3 ---");
        Order order3 = new Order("ORDER003", "Trần Thị C");
        order3.addProduct(productManager.findProductById("ELEC001"));
        order3.addProduct(productManager.findProductById("ELEC002"));
        order3.setPaymentMethod(new MomoPayment());
        order3.displayOrderInfo();
        order3.checkout();
        
        // Demo thêm phương thức thanh toán mới
        System.out.println("\n--- DEMO MỞ RỘNG THANH TOÁN ---");
        Order order4 = new Order("ORDER004", "Lê Văn D");
        order4.addProduct(productManager.findProductById("FOOD001"));
        order4.setPaymentMethod(new BankTransferPayment());
        order4.displayOrderInfo();
        order4.checkout();
    }
}