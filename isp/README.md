# Interface Segregation Principle (ISP)

**A class should not be forced to implement methods that it does not need.**

## Bad design — printer management

```mermaid
flowchart TD
    M["Machine interface<br/>print(), scan(), fax()"] --> B["BasicPrinter<br/>print(): supported<br/>scan(), fax(): unsupported"]
    style B fill:#fee2e2,stroke:#dc2626,color:#991b1b
```

[BadDesign.java](BadDesign.java): a basic printer has to implement scan and fax even though it cannot perform those operations.

## Good design

```mermaid
flowchart TD
    P["Printer<br/>print()"] --> B["BasicPrinter"]
    P --> A["AdvancedPrinter"]
    S["Scanner<br/>scan()"] --> A
    F["Fax<br/>fax()"] --> A
    style B fill:#dcfce7,stroke:#16a34a,color:#166534
    style A fill:#dcfce7,stroke:#16a34a,color:#166534
```

[GoodDesign.java](GoodDesign.java): split the large interface into smaller interfaces. Each class implements only the operations it supports.

## How to use

```java
Printer basic = new BasicPrinter();
basic.print();

AdvancedPrinter advanced = new AdvancedPrinter();
advanced.print();
advanced.scan();
advanced.fax();
```

## Real-world example — PayFlow

Separate PaymentOperations (transfer), WalletOperations (balance) and AdminOperations (manage users). Regular users should not depend on admin operations.

## Remember

**Large interface → Smaller interfaces → Implement only what you need.**

## Practice

Design a food delivery system with three roles: Customer (order food), Restaurant (prepare food), and DeliveryPartner (deliver food). Create separate interfaces for each role.

## Run

```bash
javac -d out isp/BadDesign.java isp/GoodDesign.java
java -cp out isp.BadDesign
java -cp out isp.GoodDesign
```
