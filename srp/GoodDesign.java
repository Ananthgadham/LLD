package srp;

// Responsibility: invoice business logic.
class Invoice {
    private final int price;
    private final int quantity;

    Invoice(int price, int quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    public int calculateTotal() {
        return price * quantity;
    }
}

// Responsibility: invoice presentation.
class InvoicePrinter {
    public void print(Invoice invoice) {
        System.out.println("Total: " + invoice.calculateTotal());
    }
}

// Responsibility: invoice persistence.
class InvoiceRepository {
    public void save(Invoice invoice) {
        // Simulated database operation for learning SRP.
        System.out.println("Saving invoice to DB");
    }
}

// Coordinates the operations.
public class GoodDesign {
    public static void main(String[] args) {
        Invoice invoice = new Invoice(100, 5);
        InvoicePrinter printer = new InvoicePrinter();
        InvoiceRepository repository = new InvoiceRepository();

        printer.print(invoice);
        repository.save(invoice);
    }
}
