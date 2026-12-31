package ocp;

// Violates OCP: each new payment type requires modifying PaymentService.
public class BadDesign {
    static class PaymentService {
        public void pay(String type, int amount) {
            if (type.equals("UPI")) {
                System.out.println("UPI payment: " + amount);
            } else if (type.equals("CARD")) {
                System.out.println("Card payment: " + amount);
            }
        }
    }

    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        service.pay("UPI", 500);
        service.pay("CARD", 1000);
    }
}
