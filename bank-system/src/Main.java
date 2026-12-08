import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        BankAccount account = new BankAccount(1000.00);

        System.out.println("Enter withdraw amount :");

        double inputDouble = input.nextDouble();



        // Exit validation//
        if(account.withdraw(inputDouble)){
            System.out.println( "Withdraw successful");
            System.out.println(account.toString());
        }
        else{System.out.println("Withdrawal denied"
                + "\n"
                + account.toString());



        }

        //DEPOSIT VALIDATION//
        System.out.print("type the deposit quantity :");
        double inputDeposit= input.nextDouble();
        if(account.deposit(inputDeposit)){
            System.out.print("deposit succeed :");
            System.out.print("The current balance is :" + account.getBalance());
        }
        else{
            System.out.print("deposit failed");
        }

        input.close();
    }

}
