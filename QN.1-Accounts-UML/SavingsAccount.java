// Concrete implementation of a savings account with interest features
public class SavingsAccount extends Account {
    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        // Refuse any request that takes the balance below zero
        if (amount > 0 && (this.balance - amount) >= 0) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    public void addInterest() {
        // Adds rate% of the balance to the current balance
        double interest = this.balance * (this.rate / 100.0);
        this.balance += interest;
    }
}