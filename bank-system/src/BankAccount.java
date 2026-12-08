public class BankAccount {
    private double balance;
    private double deposit;

    public BankAccount(double amount) {
        this.balance = amount;
    }

    @Override
    public String toString(){
        return "The current balance is :" + this.balance + "\n";

    }
    //getters//

    public double getBalance(){

        return balance;
    }

    public double getDeposit(){
        return deposit;
    }
    //withdraw validation//
    public boolean withdraw(double amount ){
        if(getBalance() < amount){
            return false;
        }
        if(amount <= 0){
            return false;
        }
        this.balance = getBalance() - amount;
        return true;

    }
    //DEPOSIT//
    public boolean deposit(double amount){
     if (getBalance() < amount){
      return false;
     }
     else if( getBalance() <= 0){
         return false;
     }
     this.balance += amount;
     return true;
    }

}
