class Account {
    double principle;
    double rate;
    double time;
    Account(double principle, double rate, double time){
        this.principle=principle;
        this.rate=rate;
        this.time=time;
    }
    public double calculateInterest(){
        double interest = (principle * rate * time)/100;
        return interest;
    }

}

class SavingAccount extends Account {
    SavingAccount(double principle, double rate, double time){
        super(principle, rate, time);
    }
    @Override
    public double calculateInterest() {
        double interest = (principle * rate * time) / 100;
        return interest;
    }
}

class CurrentAccount extends Account {
    CurrentAccount(double principle, double rate, double time){
        super(principle, rate, time);
    }
    @Override
    public double calculateInterest() {
        double interest = (principle * rate * time) / 100;
        return interest;
    }
}

public class MethodOverridingEx {
    public static void main(String[] args) {
        SavingAccount s = new SavingAccount(1000, 5, 2);
        double SavingAccountInterest = s.calculateInterest();
        System.out.println("Saving Account Interest is: " + SavingAccountInterest);
        CurrentAccount c = new CurrentAccount(2000, 7, 3);
        double CurrentAccountInterest = c.calculateInterest();
        System.out.println("Current Account Interest is: " + CurrentAccountInterest);
    }
}



