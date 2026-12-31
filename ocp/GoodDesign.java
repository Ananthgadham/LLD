package ocp;

interface Payment {
    void pay(int amount);
}

class UPIPayment implements Payment {
    public void pay(int amount) {
        System.out.println("UPI payment: " + amount);
    }
}

class CardPayment implements Payment {
    public void pay(int amount) {
        System.out.println("Card payment: " + amount);
    }
}

// New extension: PaymentService stays unchanged.
class WalletPayment implements Payment {
    public void pay(int amount) {
        System.out.println("Wallet payment: " + amount);
    }
}

class PaymentService {
    public void processPayment(Payment payment, int amount) {
        payment.pay(amount);
    }
}

public class GoodDesign {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        service.processPayment(new UPIPayment(), 500);
        service.processPayment(new CardPayment(), 1000);
        service.processPayment(new WalletPayment(), 200);
    }
}
