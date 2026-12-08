import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        BankAccount account = new BankAccount(1000.00);

        System.out.println("Enter withdraw amount :");

        double withdrawValue = input.nextDouble();


        // Exit validation//
        if(account.withdraw(withdrawValue)){
            System.out.println( "Withdraw successful");
            System.out.println(account.toString());
        }
        else{System.out.println("Withdrawal denied"
                + "\n"
                + account.toString());



        }

        //DEPOSIT VALIDATION//
        input.close();
    }

}
