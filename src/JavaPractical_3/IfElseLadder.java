package JavaPractical_3;
import java.util.Scanner;

public class IfElseLadder {

    //mark
    void grade(int mark) {
        if (mark >= 90) {
            System.out.println("A");
        } else if (mark >=75) {
            System.out.println("B");
        } else if (mark >=50) {
            System.out.println("C");
        } else {
            System.out.println("Fail");
        }
    }
//ticket counter
    void railwayTicketCounter(int age){
        int ticketPrice=100;
        if(age<5){
            System.out.println("below 5 is Travel free");
        }else if(age<18){
            System.out.println("below 18 is half payment:"+(ticketPrice/2));
        }else if (age<60){
            System.out.println("full pay:"+ticketPrice);
        }else{
            System.out.println("senior citizen 30% discount:"+(ticketPrice*0.7));
        }
    }

    //tax system
    double tax;
    void taxSystem(long salary){
        if (salary<=25000){
            this.tax=0;
        }else if(salary<=50000){
            this.tax=salary*.05;
        }else if(salary<100000){
            this.tax=salary*.10;
        }else{
            this.tax=salary*.20;
        }
        System.out.println("you pay the tax is:"+this.tax);
    }

    //shopping app
    double discount;
    void shoppingApp(double totalAmount){
        if (totalAmount>=5000){
            this.discount=.20;
        }else if(totalAmount>=3000){
          this.discount=.10;
        }else{
            this.discount=.05;
        }
        double finalAmount= totalAmount - (totalAmount*this.discount);
        System.out.println("Applied the discount:"+(this.discount*100));
        System.out.println("final amount:"+finalAmount);
    }
    //movie ticket system
    int price;
    void movieTicketSystem(String time) {
        if (time.equalsIgnoreCase("morning")) {//equalsIgnoreCase usually work in string comparison and ignore uppercase and Lowercase
            this.price = 100;
        } else if (time.equalsIgnoreCase("afternoon")) {
            this.price = 150;
        } else if (time.equalsIgnoreCase("night")) {
            this.price = 200;
        } else {
            System.out.println("invalid show");
        }
        if (price > 0) {
            System.out.println("Your ticket amount is :" + this.price);
        }else{
            System.out.println("invalid");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IfElseLadder ob = new IfElseLadder();

        //mark
        System.out.println("Enter your mark:");
        int mark = sc.nextInt();
        ob.grade(mark);

        //railway counter
        System.out.print("enter your age :");
        int age=sc.nextInt();
        ob.railwayTicketCounter(age);

        //tax system
        System.out.println("enter your salary for month:");
        long salary=sc.nextLong();
        ob.taxSystem(salary);

        //shopping app
        System.out.println("Enter your total amount:");
        double totalAmount=sc.nextDouble();
        ob.shoppingApp(totalAmount);

        //ticket booking system
        System.out.println("Enter your show time(morning/afternoon,night):");
        String time=sc.nextLine();
        ob.movieTicketSystem(time);

    }
}

