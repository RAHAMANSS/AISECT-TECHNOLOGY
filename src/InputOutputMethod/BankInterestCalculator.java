package InputOutputMethod;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class BankInterestCalculator {
    public static void main(String[] args) throws IOException{
        BufferedReader read=new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Banking interset calculator");
        System.out.println("Enter your name:");
        String name=read.readLine();
        System.out.println("Enter your bank amount:");
        double amount=Double.parseDouble(read.readLine());
        System.out.println("Enter annual interest rate:" );
        double interest=Double.parseDouble(read.readLine());
        System.out.println("Enter time of Year:");
        int year=Integer.parseInt(read.readLine());

        double interest_rate=amount*interest*year;
        System.out.println("your annual interest rate is:"+interest_rate);


    }
}
