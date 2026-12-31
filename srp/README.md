# Single Responsibility Principle (SRP)

**Key idea:** A class should have only one reason to change.

## Bad design vs good design

[BadDesign.java](BadDesign.java): `Invoice` calculates totals, prints invoices and saves them to a database. Changes to business rules, printing or storage all affect one class.

[GoodDesign.java](GoodDesign.java): separate these independent responsibilities.

| Class | Responsibility | Reason to change |
| --- | --- | --- |
| Invoice | Calculate total | Pricing rules change |
| InvoicePrinter | Print invoice | Output format changes |
| InvoiceRepository | Save invoice | Storage mechanism changes |

**Remember:** One class → One responsibility → One reason to change.

Ask: *Why might this class need to change?* If unrelated requirements cause changes, consider separating the responsibilities.

SRP is not one method per class. Related methods can stay together. Benefits: high cohesion, easier testing and maintenance.

## Run from the repository root

```bash
javac -d out srp/BadDesign.java srp/GoodDesign.java
java -cp out srp.BadDesign
java -cp out srp.GoodDesign
```

Both examples print:

```text
Total: 500
Saving invoice to DB
```

Database operations are simulated; no database is required.

## Practice

Refactor a Student class that calculates grades, stores student records and sends result emails. Separate the responsibilities yourself.

**PayFlow example:** Keep transfer rules in TransactionService, database access in WalletRepository, Redis caching in CacheService and notification delivery in NotificationService.
