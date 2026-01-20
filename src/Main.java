import com.ey.atmmachine.AtmOperationsImp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AtmOperationsImp atmOperationsImp=new AtmOperationsImp();
      int atmnumber=12345;
       int atmpin=1234;
       Scanner scan=new Scanner(System.in);
       System.out.println("Welcome to Atm Machine");
       System.out.println("Enter a atm number");
       int atmNumber=scan.nextInt();
       System.out.println("enter a atm pin number");
       int atmPin=scan.nextInt();
       if(atmnumber==atmNumber && atmpin==atmPin){
           while(true){
               System.out.println("1. View Balance\n2.Deposit Amount\n3.WithDraw Amount\n4. Mini statement 5. Exit");
               System.out.println("enter your choice!!!");
               int choice=scan.nextInt();
               if(choice==1){
                   // view balance
                   atmOperationsImp.viewBalance();
               }
               else if(choice ==2){
                   // Deposit
                   System.out.println("enter a  deposit Amount!!");
                   Double depositAmount=scan.nextDouble();
                   atmOperationsImp.depositAmount(depositAmount);
               }
               else if(choice==3){
                   // Withdraw
                   System.out.println("enter a Withdraw Amount !!!");
                   Double WithdrawAmount= scan.nextDouble();
                   atmOperationsImp.withdrawAmount(WithdrawAmount);
               }
               else if(choice==4){
                   // Mini statement
                 atmOperationsImp.miniStatement();
               }
               else if(choice==5){
                   System.out.println("Please collect your Atm Card..\n Thank you for using ATM machine !!!");
                   System.exit(0);
               }
               else{
                   System.out.println("please enter a valid choice!!!");
               }
           }
       }
       else{
           System.out.println(" entered invalid pin number or atm pin number");
            System.exit(0);
       }
    }
}