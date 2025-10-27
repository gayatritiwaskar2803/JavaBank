public class SavingAccount extends Account {
    private double interestRate;

    // Constructor Overloading
    public SavingAccount(String accountHolderName, double initialBalance) {
        super(accountHolderName, initialBalance);
        this.interestRate = 0.05;
    }

    public SavingAccount(String accountHolderName, double initialBalance, double interestRate) {
        super(accountHolderName, initialBalance);
        this.interestRate = interestRate;
    }

    // Method overriding
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add("Savings Withdrawal: " + amount);
            System.out.println("Withdrawn from savings: " + amount);
        } else {
            System.out.println("Withdrawal failed in savings account.");
        }
    }

    // Add interest
    public void addInterest() {
        double interest = balance * interestRate;
        balance += interest;
        transactions.add("Interest added: " + interest);
        System.out.println("Interest of " + interest + " added to balance.");
    }
}
