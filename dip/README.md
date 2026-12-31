# Dependency Inversion Principle (DIP)

**High-level and low-level modules should depend on abstractions, not concrete implementations.**

## Bad design — payment system

```mermaid
flowchart TD
    S["PaymentService<br/>High-level module"] --> U["UPIPayment<br/>Concrete implementation"]
    style U fill:#fee2e2,stroke:#dc2626,color:#991b1b
```

[BadDesign.java](BadDesign.java): PaymentService creates UPIPayment directly, making the service tightly coupled to UPI. Switching payment types requires modifying it.

## Good design

```mermaid
flowchart TD
    S["PaymentService<br/>High-level module"] --> P["Payment interface<br/>pay()"]
    U["UPIPayment"] -. implements .-> P
    C["CardPayment"] -. implements .-> P
    style P fill:#dcfce7,stroke:#16a34a,color:#166534
```

[GoodDesign.java](GoodDesign.java): both the high-level service and the concrete payment classes depend on the Payment interface. Supply the payment object through the constructor, instead of creating it inside the service.

## How to use

```java
PaymentService service = new PaymentService(new UPIPayment());
service.processPayment();

// Switch payment method without modifying PaymentService.
PaymentService cardService = new PaymentService(new CardPayment());
cardService.processPayment();
```

Passing a dependency from outside is called Dependency Injection (DI). Constructor injection is one technique that helps implement DIP.

## Real-world example — PayFlow

Make TransactionService depend on a Cache interface instead of RedisCache directly. Then Redis and in-memory cache implementations can be substituted without modifying the service, provided they satisfy the same contract.

## Remember

**Depend on what an object does, not which concrete class does it.**

## Practice

Build a NotificationService supporting EmailNotification and SMSNotification using constructor injection.

## Run from the repository root

```bash
javac -d out dip/BadDesign.java dip/GoodDesign.java
java -cp out dip.BadDesign
java -cp out dip.GoodDesign
```

Payments are simulated for learning purposes.
