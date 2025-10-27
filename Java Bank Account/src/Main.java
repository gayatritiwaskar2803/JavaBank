
public class Main {

	public static void main(String[] args) {
		SavingAccount acc1 = new SavingAccount("Gayatri Tiwaskar",50000);	
				
				acc1.deposit(2000);
		        acc1.withdraw(1000);
		        acc1.addInterest();
		        
		        acc1.showBalance();
		        acc1.showTransactions();	
	
	}
}
