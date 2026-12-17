class BankAccount {
    private String accountNumber;
    private double balance;
    BankAccount(String accountNumber, double balance){
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
    public void deposit(double amount){
        if(amount > 0){
            balance = balance + amount;
            System.out.println("amount deposited : " + amount);
        }
        else{
            System.out.println("Negative amount can not deposite.");
        }
    }

    public void withdrawal(double amount){
        if(amount >0 && amount<=balance){
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Amount withdrawn: " + amount);
        }
        else{
            System.out.println("Not enough money");
        }
    }

    public void getbalance(){
        System.out.println("Account number : " + this.accountNumber);
        System.out.println("Total Balance : " + this.balance);
    }

}

public class EncapsulationEx {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("234566788", 2500);
        account.deposit(500);
        account.withdrawal(1000);
        account.getbalance();

    }
}
