public class Account {
    public String accountNumber;
    public double balance;
    public AccountState accountState;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountState = new ActiveState(); // Default to active state
    }

    public void deposit(double amount) {
        accountState.deposit(this, amount);
    }

    public void withdraw(double amount) {
        accountState.withdraw(this, amount);
    }

    public void activate() {
        accountState.activate(this);
    }

    public void suspend() {
        accountState.suspend(this);
    }

    public void close() {
        accountState.close(this);
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber + ", Balance: " + balance;
    }
}
