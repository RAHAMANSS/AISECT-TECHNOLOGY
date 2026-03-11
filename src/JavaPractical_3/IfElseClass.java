package JavaPractical_3;
import java.util.Scanner;

public class IfElseClass {
    void studentMark(int mark) {
        if (mark >= 40) {
            System.out.println("pass");
        } else {
            System.out.println("fail");
        }

    }

    void onlinePayment(boolean checkPayment) {
        if (checkPayment) {
            System.out.println("order placed");
        } else {
            System.out.println("payment failed");
        }
    }

    void trafficSystem(boolean red) {
        if (red) {
            System.out.println("stop");
        } else {
            System.out.println("move");
        }
    }

    void checkPassword(Boolean pass) {
        if (pass) {
            System.out.println("login");
        } else {
            System.out.println("incorrect password try again:");
        }
    }

    void trackGPS(boolean gps){
        if(gps){
            System.out.println("GPS turned On");
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IfElseClass ob = new IfElseClass();

        //student mark
        System.out.println("Enter your mark:");
        int mark = sc.nextInt();
        ob.studentMark(mark);

        //online payment
        System.out.println("was payment is successfully received(true/false)");
        boolean checkPayment = sc.nextBoolean();
        ob.onlinePayment(checkPayment);

        //traffic system
        System.out.println("check the signal light red is (true/false)");
        boolean red = sc.nextBoolean();
        ob.trafficSystem(red);

        //password system
        System.out.println("check your password (true/false):");
        boolean pass = sc.nextBoolean();
        ob.checkPassword(pass);

        //Gps
        System.out.println("check your GPS location on(true/false)");
        boolean gps=sc.nextBoolean();
        ob.trackGPS(gps);
    }
}

