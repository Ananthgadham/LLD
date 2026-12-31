package lsp;

// Common contract: all accounts support deposits.
class Account {
    void deposit() {
        System.out.println("Money deposited");
    }
}

class SavingsAccount extends Account {
    void withdraw() {
        System.out.println("Money withdrawn");
    }
}

// This simplified fixed deposit account does not promise withdrawals.
class FixedDepositAccount extends Account {}

public class GoodDesign {
    public static void main(String[] args) {
        Account a = new SavingsAccount();
        a.deposit();

        Account b = new FixedDepositAccount();
        b.deposit();
    }
}
