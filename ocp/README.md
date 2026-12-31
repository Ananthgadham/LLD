# Open/Closed Principle (OCP)

## 1. Definition

**Software entities should be open for extension but closed for modification.**

- Open for extension: add new functionality.
- Closed for modification: avoid changing existing, working code whenever a new feature is added.

## 2. Bad design — without OCP

[BadDesign.java](BadDesign.java) mixes payment methods in a single service:

```java
class PaymentService {
    public void pay(String type, int amount) {
        if (type.equals("UPI")) {
            System.out.println("UPI payment: " + amount);
        } else if (type.equals("CARD")) {
            System.out.println("Card payment: " + amount);
        }
    }
}
```

Adding PayPal, wallets or net banking requires modifying the existing PaymentService every time. This violates OCP.

## 3. Good design — with OCP

[GoodDesign.java](GoodDesign.java) uses interfaces and polymorphism.

```java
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

class PaymentService {
    public void processPayment(Payment payment, int amount) {
        payment.pay(amount);
    }
}
```

Use the service:

```java
PaymentService service = new PaymentService();
service.processPayment(new UPIPayment(), 500);
service.processPayment(new CardPayment(), 1000);
```

## 4. Visual understanding

```mermaid
flowchart TD
    S["PaymentService<br/>processPayment(Payment, int)"] --> P["«interface» Payment<br/>pay(int amount)"]
    P -->|implemented by| U["UPIPayment"]
    P -->|implemented by| C["CardPayment"]
    P -->|implemented by| W["WalletPayment<br/>New extension"]
    style W fill:#dcfce7,stroke:#16a34a,color:#166534
```

**Add new payment methods without modifying PaymentService.**

## 5. Adding new functionality

Tomorrow, support wallet payments by adding a new class:

```java
class WalletPayment implements Payment {
    public void pay(int amount) {
        System.out.println("Wallet payment: " + amount);
    }
}
```

```java
service.processPayment(new WalletPayment(), 200);
```

PaymentService stays unchanged. That is OCP.

## 6. How to remember

| Revision topic | Notes |
| --- | --- |
| Pattern | Open/Closed Principle |
| Key idea | Extend, don't modify |
| Problem | Repeated changes to existing business logic |
| Solution | Interfaces and polymorphism |
| Example | Payment methods |
| Benefit | Extensibility and reduced regression risk |

**Memory trick: New feature → New implementation → Existing logic untouched.**

OCP does not mean you should never modify existing code. It means designing predictable extension points where new functionality can be introduced without unnecessary modifications.

## 7. Practice exercise

Implement a notification system supporting email, SMS and WhatsApp. Then add push notifications without modifying the existing NotificationService.

## Run from the repository root

```bash
javac -d out ocp/BadDesign.java ocp/GoodDesign.java
java -cp out ocp.BadDesign
java -cp out ocp.GoodDesign
```

Expected output for GoodDesign:

```text
UPI payment: 500
Card payment: 1000
Wallet payment: 200
```

Payments are simulated for learning purposes; no actual money is transferred.
