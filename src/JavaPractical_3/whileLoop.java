package JavaPractical_3;
import java.util.Scanner;

public class whileLoop {

    //password
    void passwordChecking(){
        Scanner sc=new Scanner(System.in);
        String correctPassword="Rahaman@302";
        String input;
        int attempt=3;
        while(attempt>0){
            System.out.println("Enter your password:");
            input=sc.nextLine();
            if(input.equals(correctPassword)){//string comparison
                System.out.println("access granted");
            }else{
                attempt--;
                if(attempt>0){
                    System.out.println("wrong password! attempt left:"+attempt);
                }else{
                    System.out.println("too many time use the incorrect password so your account is temporary blocked ");
                }
            }
        }

    }

    //timer count
    void timeCount(){
        int time=30;
        while(time>=0){
            System.out.println("timer count start:"+time+" seconds");
            time--;
        }

    }

    //balance detecting
    void balanceDetecting(){
        int balance =2000;
        while(balance>=0){
            System.out.println("Balance:"+balance);
            balance-=200;
        }
        System.out.println("insufficient balance");
    }

    //player health
    void playerHealth(){
        int health=100;
        while(health>=0){
            System.out.println("player health:"+health);
            health-=5;
            if(health==0){
                System.out.println("player is eliminated this game");
            }
        }
    }

    public static void main(String[] args){
        whileLoop ob=new whileLoop();
        //Scanner sc=new Scanner(System.in);

        //password
       // ob.passwordChecking();
       // ob.timeCount();
        //ob.balanceDetecting();
        ob.playerHealth();
    }
}
