class BankAccount{
	String accountHolder;
	double balance;
	
	void deposite(double amount){
		balance = balance + amount;
		System.out.println("Deposite amount is : " + amount);
		System.out.println("Total amount after deposite is : " + balance);
	}
	
	void withdrawal(double amount){
		if( amount <= balance ){
			balance = balance - amount;
			System.out.println("withdrawal amount is : " + amount);
			System.out.println("Withdrawal Successful " );
		}
		else{
			System.out.println("Balance insufficient");
		}
	}
	
	void displayBalance(){
		System.out.println("Account holder name is : " + accountHolder);
		System.out.println("Initial Balance is : " + balance);
	}
}

class BankDetails 
{
	public static void main(String[] args) 
	{
		BankAccount b = new BankAccount();
		b.accountHolder = "SHIVANI RAO ";
		b.balance = 5000; 
		b.displayBalance();
		b.deposite(2000);
		b.withdrawal(1000);
		

		
	}
}
