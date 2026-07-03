// Concrete implementation of a current/checking account with overdraft facilities
public class CurrentAccount extends Account {
    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        // Allow the balance to go negative down to the specified overdraft limit
        if (amount > 0 && (this.balance - amount) >= -this.overdraft) {
            this.balance -= amount;
            return true;
        }
        return false;
    }
}