# Liskov Substitution Principle (LSP)

**A child object should be usable in place of its parent without breaking the expected behaviour.**

## Bad design — bank account

```mermaid
flowchart TD
    A["Account<br/>withdraw()"] --> S["SavingsAccount<br/>Withdrawal supported"]
    A --> F["FixedDepositAccount<br/>Throws exception"]
    style S fill:#dcfce7,stroke:#16a34a,color:#166534
    style F fill:#fee2e2,stroke:#dc2626,color:#991b1b
```

In [BadDesign.java](BadDesign.java), the parent promises withdrawal, but the fixed deposit account throws an exception:

```java
Account account = new FixedDepositAccount();
account.withdraw(); // Runtime exception
```

## Good design

```mermaid
flowchart TD
    A["Account<br/>deposit()"] --> S["SavingsAccount<br/>deposit(), withdraw()"]
    A --> F["FixedDepositAccount<br/>deposit()"]
    style S fill:#dcfce7,stroke:#16a34a,color:#166534
    style F fill:#dcfce7,stroke:#16a34a,color:#166534
```

In [GoodDesign.java](GoodDesign.java), only common behaviour belongs in the parent. Withdrawal belongs to the savings account.

## How to use

```java
Account a = new SavingsAccount();
a.deposit();

Account b = new FixedDepositAccount();
b.deposit();
```

Both accounts satisfy the same contract. In this simplified banking example, a fixed deposit does not promise unrestricted withdrawals. Real banking rules may differ.

## Remember

**Parent promises → Child fulfils.**

Don't force a child class to support functionality it cannot provide.

## Practice

Design a payment system with refundable card payments and non-refundable payments, without forcing every payment type to support `refund()`.

## Run

From the repository root:

```bash
javac -d out lsp/BadDesign.java lsp/GoodDesign.java
java -cp out lsp.BadDesign
java -cp out lsp.GoodDesign
```

The bad design intentionally throws a runtime exception. The good design prints two successful deposits. No real banking operations are performed.
