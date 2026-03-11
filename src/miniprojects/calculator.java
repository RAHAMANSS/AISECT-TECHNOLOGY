package miniprojects;
import java.util.Scanner;
public class calculator {
    Scanner sc=new Scanner(System.in);

    void display() {
        int choice;

        do {
            System.out.println("1.Addition");
            System.out.println("2.subtraction");
            System.out.println("3.Multiplication");
            System.out.println("4.Division");
            System.out.println("5.Exit");

            System.out.println("Enter your choice(1-4):");
            choice = sc.nextInt();

            System.out.println("Enter first number:");
            int a = sc.nextInt();

            System.out.println("Enter second number:");
            int b = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Result:" + this.add(a, b));
                    break;
                case 2:
                    System.out.println("Result:" + this.sub(a, b));
                    break;
                case 3:
                    System.out.println("Result:" + this.mul(a, b));
                    break;
                case 4:
                    System.out.println("Result:" + this.div(a, b));
                    break;
                default:
                    System.out.println("Exit");
                    break;
            }
        } while (choice != 5);
        System.out.println("invalid choice!try again:");
    }
    int add(int a,int b){
        return a+b;
    }

    int sub(int a,int b){
        return a-b;
    }

    int mul(int a,int b){
        return a*b;
    }

    double div(int a,int b){
        return a/b;
    }



    public static void main(String[] args){
        calculator ob=new calculator();
        ob.display();
    }
}
