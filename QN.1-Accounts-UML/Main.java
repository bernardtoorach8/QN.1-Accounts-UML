public class Main {
    public static void main(String[] args) {
        System.out.println(" Creating Customer ");
        // Create a new customer
        Customer customer = new Customer("Toorach  Bernard");
        System.out.println("Customer created: Toorach  Bernard\n");

        System.out.println(" Creating Accounts for Customer");
        // Create a Savings Account (Rate: 5%)
        SavingsAccount savings = new SavingsAccount("SAV-101", 1000000.0, 5.0);
        // Create a Current Account (Overdraft Limit: UGX:500000)
        CurrentAccount current = new CurrentAccount("CUR-202", 200000.0, 500000.0);

        // Associate accounts with the customer
        customer.addAccount(savings);
        customer.addAccount(current);

        // Display initial statements
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total Worth: UGX:" + customer.totalWorth() + "\n");

        System.out.println(" Testing Transactions ");

        // 1. Test Savings Account Withdrawal (Valid & Invalid)
        System.out.println("Attempting to withdraw UGX:400000 from Savings...");
        boolean res1 = savings.withdraw(400000.0);
        System.out.println("Withdrawal successful? " + res1 + " | " + savings.generateStatement());

        System.out.println("Attempting to withdraw UGX:700000 from Savings (Should fail - no negative balance allowed)...");
        boolean res2 = savings.withdraw(700000.0);
        System.out.println("Withdrawal successful? " + res2 + " | " + savings.generateStatement());

        // 2. Test Interest Accrual on Savings
        System.out.println("Applying 5% interest to Savings...");
        savings.addInterest(); // Applies interest on remaining balance
        System.out.println(savings.generateStatement() + "\n");

        // 3. Test Current Account Overdraft Withdrawal (Valid & Invalid)
        System.out.println("Attempting to withdraw UGX:250000 from Current (Triggers overdraft)...");
        boolean res3 = current.withdraw(250000.0); // Balance becomes -50,000
        System.out.println("Withdrawal successful? " + res3 + " | " + current.generateStatement());

        System.out.println("Attempting to withdraw UGX:600000 from Current (Should fail - exceeds UGX:500000 overdraft limit)...");
        boolean res4 = current.withdraw(600000.0);
        System.out.println("Withdrawal successful? " + res4 + " | " + current.generateStatement() + "\n");

        // 4. Test Deposit
        System.out.println("Depositing UGX:300000 into Current Account...");
        current.deposit(300000.0); // Balance goes from -50,000 to +250,000
        System.out.println(current.generateStatement() + "\n");

        System.out.println(" Final Account Summary for Customer: " + "Toorach  Bernard");
        System.out.println("Final Total Worth for " + "Toorach  Bernard" + ": UGX:" + customer.totalWorth());
    }
}