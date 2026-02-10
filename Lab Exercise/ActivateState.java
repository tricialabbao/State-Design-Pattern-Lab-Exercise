public class ActiveState implements AccountState {
    @Override
    public void deposit(Account account, double amount) {
        account.balance += amount;
        System.out.println(account.toString());
    }

    @Override
    public void withdraw(Account account, double amount) {
        if (account.balance >= amount) {
            account.balance -= amount;
            System.out.println(account.toString());
        } else {
            System.out.println("Insufficient funds");
        }
    }

    @Override
    public void activate(Account account) {
        System.out.println("Account is already activated!");
    }

    @Override
    public void suspend(Account account) {
        account.accountState = new SuspendedState();
        System.out.println("Account is suspended!");
    }

    @Override
    public void close(Account account) {
        account.accountState = new ClosedState();
        System.out.println("Account is closed!");
    }
}
