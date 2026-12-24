abstract class Payment {
    double amount;
    Payment(double amount) {
        this.amount = amount;
    }
    abstract void processPayment();
}
class UPIPayment extends Payment {
    UPIPayment(double amount) {
        super(amount);
    }
    @Override
    void processPayment() {
        System.out.println("UPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using UPI");
    }
}
class CreditCardPayment extends Payment {
    CreditCardPayment(double amount) {
        super(amount);
    }
    @Override
    void processPayment() {
        System.out.println("Credit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Credit Card");
    }
}
class CashPayment extends Payment {
    CashPayment(double amount) {
        super(amount);
    }
    @Override
    void processPayment() {
        System.out.println("Cash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}
public class PaymentProcessor {
    public static void main(String[] args) {
        Payment p = new UPIPayment(1500);
        p.processPayment();
        System.out.println();
        Payment p1 = new CreditCardPayment(2500);
        p1.processPayment();
        System.out.println();
        Payment p2 = new CashPayment(500);
        p2.processPayment();
    }
}
