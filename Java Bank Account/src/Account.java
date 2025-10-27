import java.util.ArrayList;
public class Account {
	protected String accountHolderName;
	protected double balance;
	protected ArrayList<String> transactions;
	
	//Constructor
	public Account(String accountHolderName,double initialBalance) {
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.transactions = new ArrayList<>() ;
		transactions.add("Account created with balance:"+initialBalance);
		}
	
	// Deposit method
	
	public void deposit(double amount) {
		if (amount > 0) {
			balance +=amount;
			transactions.add("Deposited:" +amount);
			System.out.println("Successfully deposited:"+amount);
		}
		else {
			System.out.println("Invalid deposit amount.");
		}
	}
	
	// withdraw method
	
	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
			transactions.add("Withdraw:" +amount);
			System.out.println("Successfully withdraw:" +amount);
		}
		else {
			System.out.println("Insufficient balance or invalid amount.");
		}
	}
	
	//Display balance
	
	public void showBalance() {
		System.out.println("Current balance:"+balance);
	}
	
	//show transaction history 
	
	public void showTransactions() {
		System.out.println("Transaction History:");
		for (String t : transactions) {
			System.out.println(t);
		}
	}
}
