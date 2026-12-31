package srp;

// Violates SRP: business logic, presentation and persistence are mixed.
public class BadDesign {
    static class Invoice {
        private final int price;
        private final int quantity;

        Invoice(int price, int quantity) {
            this.price = price;
            this.quantity = quantity;
        }

        public int calculateTotal() {
            return price * quantity;
        }

        public void printInvoice() {
            System.out.println("Total: " + calculateTotal());
        }

        public void saveToDatabase() {
            System.out.println("Saving invoice to DB");
        }
    }

    public static void main(String[] args) {
        Invoice invoice = new Invoice(100, 5);
        invoice.printInvoice();
        invoice.saveToDatabase();
    }
}
