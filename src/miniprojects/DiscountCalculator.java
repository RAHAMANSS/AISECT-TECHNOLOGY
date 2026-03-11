package miniprojects;
import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;
public class DiscountCalculator {
    Scanner sc=new Scanner(System.in);
    Map <String,Integer> menu=new HashMap<>();
   int totalAmount;
    void items() {
        menu.put("Laptop", 50000);
        menu.put("Smartphone", 20000);
        menu.put("Monitor" ,10000 );
        menu.put("CPU",15000);
        menu.put("Headphones", 1500);
        menu.put("Keyboard", 2000);
        menu.put("mouse",1000);
        menu.put("Laptop Bag",800);
    }

    void display(){
        System.out.println("1.Laptop-rs.50000");
        System.out.println("2.smartphones-20000");
        System.out.println("3.monitor-10000");
        System.out.println("4.CPU-15000");
        System.out.println("5.Headphone-1500");
        System.out.println("6.keyboard-2000");
        System.out.println("7.mouse-1000");
        System.out.println("Laptop Bag-800");
    }

    void orderItems() {
        int choice;
        this.totalAmount = 0;
        boolean option = false;
        System.out.println("Enter your choice:");
        choice = sc.nextInt();
       do  {
            switch (choice) {
                case 1:
                    System.out.println("laptop");
                    this.totalAmount += menu.get("laptop");
                    break;
                case 2:
                    System.out.println("smartphones");
                    this.totalAmount += menu.get("smartphone");
                    break;
                case 3:
                    System.out.println("monitor");
                    this.totalAmount += menu.get("monitor");
                    break;
                case 4:
                    System.out.println("CPU");
                    this.totalAmount += menu.get("CPU");
                    break;
                case 5:
                    System.out.println("Headphones");
                    this.totalAmount += menu.get("Headphones");
                    break;
                case 6:
                    System.out.println("keyboard");
                    this.totalAmount += menu.get("keyboard");
                    break;
                case 7:
                    System.out.println("mouse");
                    this.totalAmount += menu.get("mouse");
                    break;
                case 8:
                    System.out.println("Laptop bag");
                    this.totalAmount += menu.get("Laptop Bag");
                    break;

                case 0:
                    System.out.println("exit");
                    option = true;
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");

            }

        }while(option==true);
        System.out.println("Total amount:"+totalAmount);
    }

    void discount(){
        if(totalAmount>=20000){
            totalAmount=(totalAmount*10) / 100;
            System.out.println("TotalAmount"+totalAmount);

        }else if(this.totalAmount>=50000){
            totalAmount=(totalAmount*20) /100;
            System.out.println("TotalAmount"+totalAmount);
        }else{
            System.out.println("No discount this amount:"+totalAmount);
        }
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Ecommerce");
        System.out.println("----Discount----");
        System.out.println("Above 20000 parches discount to 10%");
        System.out.println("Above 50000 parches discount to 20%");
        DiscountCalculator ob=new DiscountCalculator();
        ob.items();
        ob.display();
        ob.orderItems();
    }
}
