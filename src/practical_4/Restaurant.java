package practical_4;
import java.util.Scanner;
public class Restaurant {
    Scanner sc = new Scanner(System.in);

    //show the menu items
    void display(){
        System.out.println("1.Pizza: 150");
        System.out.println("2.Burger: 200");
        System.out.println("3.SandWish: 160");
        System.out.println("0.Exit");
    }

    void order() {
        int choice;
        int totalAmount = 0;

        do {
            System.out.println("Enter your Choice(0-3):");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter to quantity:");
                    int quantity=sc.nextInt();

                    totalAmount += 150*quantity;
                    System.out.println("You ordered Pizza:"+totalAmount);

                    System.out.println("Do you need extra topping!(yes/no):");
                    String ans=sc.next();

                    if(ans.equalsIgnoreCase("yes")){
                        System.out.println("Add extra cheese : 10");
                        totalAmount += 10;
                    }
                    break;

                case 2:
                    System.out.println("Enter to quantity:");
                    int quantity1=sc.nextInt();

                    totalAmount += 200*quantity1;
                    System.out.println("You ordered Burger:"+totalAmount);

                    System.out.println("Do you need extra topping!(yes/no):");
                    String ans1=sc.next();

                    if(ans1.equalsIgnoreCase("yes")) {
                        System.out.println("Add extra cheese : 10");
                        totalAmount += 10;
                    }
                    break;

                case 3:
                    System.out.println("Enter to quantity:");
                    int quantity2=sc.nextInt();

                    totalAmount += 160*quantity2;
                    System.out.println("You ordered Sandwich:"+totalAmount);


                    System.out.println("Do you need extra topping!(yes/no):");
                    String ans2=sc.next();

                    if(ans2.equalsIgnoreCase("yes")) {
                        System.out.println("Add extra cheese : 10");
                        totalAmount += 10;
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice ! try again");



            }
        } while (choice != 0);

        System.out.println("Total Amount:" + totalAmount);

        System.out.println("Thank you for visiting");


    }

    public static void main(String[] args){
        Restaurant rest =new Restaurant();
        rest.display();
        rest.order();
    }
}
