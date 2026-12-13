public class BankAccount {
    private final String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double openingBalance) {
        if (accountHolder == null || accountHolder.isBlank()) throw new IllegalArgumentException("Account holder is required");
        if (openingBalance < 0) throw new IllegalArgumentException("Opening balance cannot be negative");
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be positive");
        if (amount > balance) throw new IllegalStateException("Insufficient balance");
        balance -= amount;
    }

    public double getBalance() { return balance; }

    public void printSummary() {
        System.out.printf("Account holder: %s%nBalance: %.2f%n", accountHolder, balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Riya Sharma", 5000);
        account.deposit(1500);
        account.withdraw(1200);
        account.printSummary();
    }
}
