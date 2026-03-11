package ATM;
import java.util.Scanner;

public class ATM {
    private String accountNumber;
    private double balance;
    private Scanner scanner;

    ATM(String accountNumber,double balance){
        this.accountNumber=accountNumber;
        this.balance=balance;
        scanner=new Scanner(System.in);
    }

    //deposit method

    public void deposit( double amount) throws Exception{

        if(amount<=0){
            throw new Exception("Deposit amount must be positive");
        }

        balance+=amount;
    }

    //withdraw method
   public void withdraw(double amount1) throws Exception {
       if (amount1 <= 0) {
            throw new Exception("Withdraw amount must be positive");

       }
       balance-=amount1;
   }

   //check balance
    public void checkBalance(){
        System.out.println("current balance:"+balance);
    }

    public void start() {
        while (true) {
            System.out.println("\n Atm menu:");
            System.out.println("1.check balance");
            System.out.println("2.deposit");
            System.out.println("3.withdraw");
            System.out.println("4.Exit");
            System.out.println("Choose option:");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    System.out.println("Enter deposit amount:");
                    double amount = scanner.nextDouble();

                    try {
                        deposit(amount);
                        System.out.println("Deposit successfully");
                    } catch (Exception e) {
                        System.out.println("Error:" + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Enter Your withdraw amount:");
                    double amount1 = scanner.nextDouble();

                    try {
                        withdraw(amount1);
                        System.out.println("Withdraw successfully");
                    } catch (Exception e) {
                        System.out.println("Error:" + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Atm. GoodBye");
                    return;

                default:
                    System.out.println("Invalid option.Try again!");
            }

        }
    }

        public static void main(String[] args){
            ATM obj=new ATM("rahaman1234",5000);
            obj.start();

        }

}
