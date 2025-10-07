package payments;

// Lớp thanh toán tiền mặt
class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + 
                          ". Tổng tiền: " + amount + 
                          ". Thanh toán tiền mặt thành công.");
    }
}
