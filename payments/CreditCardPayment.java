package payments;

// Lớp thanh toán thẻ tín dụng
class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + 
                          ". Tổng tiền: " + amount + 
                          ". Thanh toán bằng thẻ tín dụng thành công.");
    }
}