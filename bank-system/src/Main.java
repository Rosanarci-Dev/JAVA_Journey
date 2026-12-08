import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        BankAccount account = new BankAccount(1000.00);
//
//        System.out.println("Enter withdraw amount :");
//
//        double inputDouble = input.nextDouble();



        // Exit validation//
//        if(account.withdraw(inputDouble)){
//            System.out.println( "Withdraw successful");
//            System.out.println(account.toString());
//        }
//        else{System.out.println("Withdrawal denied"
//                + "\n"
//                + account.toString());
//
//
//
//        }

        //DEPOSIT VALIDATION//
        System.out.print("Enter deposit amount :");
        double depositAmount= input.nextDouble();
        if(account.deposit(depositAmount)){
            System.out.println("deposit succeed :");
            System.out.println("The current balance is :" + account.getBalance());
        }
        else{
            System.out.println("deposit failed");
        }

        input.close();
    }

}
