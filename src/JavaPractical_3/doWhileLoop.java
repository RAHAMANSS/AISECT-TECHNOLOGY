package JavaPractical_3;
import java.util.Scanner;
public class doWhileLoop {
    Scanner sc = new Scanner(System.in);

    void atmPinCheck() {
        int correctPin = 2003;
        int input;
        do {
            System.out.println("Enter your Atm pin:");
            input = sc.nextInt();
        } while (input != correctPin);
        System.out.println("open");
    }

    //guessing number
    void guessNumber() {
        int secretNumber = 7;
        int inputNumber;
        do {
            System.out.println("Guess the number(1-10):");
            inputNumber = sc.nextInt();
        } while (inputNumber != secretNumber);
        System.out.println("you guess the number is correct");
    }

    //menu item
    String menuItem;
    int choice;

    void menuCard() {
        do {
            System.out.println("Enter your menu items:");
            this.choice = sc.nextInt();

            switch (choice) {
                case 1:
                    this.menuItem = "pizza";
                    break;
                case 2:
                    this.menuItem = "burger";
                    break;
                case 3:
                    this.menuItem = "chicken";
                    break;
                case 4:
                    this.menuItem = "biryani";
                    break;
                case 5:
                    this.menuItem = "juice";
                    break;
                case 6:
                default:
                    this.menuItem = "Exit";

            }
            System.out.println("you order menu item:" + this.menuItem);
        } while (this.choice != 6);
    }

    //survey form
    String res;
    String feedBack;
    void surveyForm(){
        do {
            System.out.println("Enter your feedback:");
            feedBack=sc.nextLine();

            System.out.println("Submit your feedback(Yes/No)");
            res=sc.nextLine();
        }while(!this.res.equalsIgnoreCase("yes"));

        System.out.println("thank you for submitting your feedback ");
    }

    //login
    String user;
    String password;
     void logIn(){
        do{
            System.out.println("Enter your username:");
            this.user=sc.nextLine();

            System.out.println("Enter your password:");
            this.password=sc.nextLine();
        }while(!(this.user.equals("admin") && this.password.equals("1234")));
        System.out.println("successfully login your id");
     }






    public static void main(String[] args) {
        doWhileLoop ob = new doWhileLoop();
         //ob.atmPinCheck();
         // ob.guessNumber();
         //ob.menuCard();
         // ob.surveyForm();
           ob.logIn();

    }

}