package JavaPractical_3;
import java.util.Scanner;

public class AtmWithdrawSystem {

    double balance;
    void Atm(double balance){
        this.balance=balance;
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter your withdraw amount:");
        int withdraw=sc.nextInt();

        if(this.balance>=withdraw){
            this.balance-=withdraw;
            System.out.println("Successfully withdrawn:"+withdraw);
            System.out.println("balance:"+this.balance);
        }else{
            System.out.println("insufficient balance:"+balance);
        }
    }

    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        AtmWithdrawSystem obj=new AtmWithdrawSystem();
        boolean pinIsVerified=false;
        int correctPin=7685 ;

        for(int i=1;i<4;i++) {
            System.out.println("Enter your Pin:");
            int pin = sc.nextInt();

            if(pin==correctPin){
                System.out.println("---successfully loggedIn to an ATM---");
                pinIsVerified=true;
                break;
            }else{
                System.out.println("your pin is wrong so try again your attempt left:"+(3-i));
            }
        }
        if(!pinIsVerified){
            System.out.println("your card is temporary blocked contact to banking");
        }
        else {
            System.out.println("enter your deposit amount:");
            double deposit = sc.nextDouble();
            double balance = deposit;
            obj.Atm(balance);


        }

    }
}
