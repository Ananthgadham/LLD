package lsp;

// Bad design: every account promises withdrawal.
public class BadDesign {
    static class Account {
        void withdraw() {
            System.out.println("Money withdrawn");
        }
    }

    static class SavingsAccount extends Account {}

    static class FixedDepositAccount extends Account {
        @Override
        void withdraw() {
            throw new UnsupportedOperationException("Withdrawal not supported");
        }
    }

    public static void main(String[] args) {
        Account account = new FixedDepositAccount();
        account.withdraw(); // LSP violation: runtime exception
    }
}
