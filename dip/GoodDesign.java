package dip;

interface Payment {
    void pay();
}

class UPIPayment implements Payment {
    public void pay() {
        System.out.println("UPI payment");
    }
}

class CardPayment implements Payment {
    public void pay() {
        System.out.println("Card payment");
    }
}

class PaymentService {
    private final Payment payment;

    PaymentService(Payment payment) {
        this.payment = payment;
    }

    void processPayment() {
        payment.pay();
    }
}

public class GoodDesign {
    public static void main(String[] args) {
        PaymentService upiService = new PaymentService(new UPIPayment());
        upiService.processPayment();

        PaymentService cardService = new PaymentService(new CardPayment());
        cardService.processPayment();
    }
}
