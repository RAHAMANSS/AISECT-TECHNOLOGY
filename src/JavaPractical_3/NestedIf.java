package JavaPractical_3;
import java.util.Scanner;

public class NestedIf {
    //ATM
    int balance;
    int withdraw;
    void ATM(int withdraw){
        this.balance=10000;
        this.withdraw=withdraw;
        if(balance>=withdraw){
                System.out.println("successfully withdraw your amount");
            }else{
            System.out.println("insufficient bank balance");
        }
    }

    //online exam
    void OnlineExam(){
        boolean loginStudent=true;
        boolean examAvailable=true;

       if(loginStudent){
           if(examAvailable){
               System.out.println("you can start the exam");
           }else{
               System.out.println("you cannot start the exam ");
           }
       }else{
           System.out.println("failed your login. try again!");
       }
    }

    //airport ticket system
    void airportTicket(){
       boolean passengerTicketIsValid=true;
       boolean passengerHasValid=true;
       if(passengerTicketIsValid){
           if(passengerHasValid){
               System.out.println("check in successfully");
           }else{
               System.out.println("check in unsuccessfully");
           }
       }else{
           System.out.println("passenger ticket  is not valid");
       }
    }

//ecommerce
    void eCommerce(){
        boolean checkItemInStock=true;
        boolean paymentHasSuccessfully=true;
        if(checkItemInStock){
            if(paymentHasSuccessfully){
                System.out.println("your order is conformed");
            }else{
                System.out.println("your order is unconformed");
            }
        }else{
            System.out.println("missing the some item in your stock");
        }
    }
//covid
    void covid(){
        boolean highFiver=true;
        boolean coldAndCough=true;
        if(highFiver){
            if(coldAndCough){
                System.out.println("check the covid test");
            }else{
                System.out.println("don't check the covid");
            }
        }else{
            System.out.println("don't have a fever");
        }
    }

    public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
     NestedIf ob =new NestedIf();

     //ATM
     System.out.println("Enter your withdraw amount:");
     int withdraw=sc.nextInt();
     ob.ATM(withdraw);

     //online class
       ob.OnlineExam();

       //airport system
        ob.airportTicket();

        //e commerce
        ob.eCommerce();

        //covid
        ob.covid();

    }

}
