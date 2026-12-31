package dip;

public class BadDesign {
    static class UPIPayment {
        void pay() {
            System.out.println("UPI payment");
        }
    }

    static class PaymentService {
        private final UPIPayment payment = new UPIPayment();

        void processPayment() {
            payment.pay();
        }
    }

    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        service.processPayment();
    }
}
