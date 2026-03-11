package InputOutputMethod;
import java.io.BufferedReader;//BufferedReader used to get the long input form user
import java.io.InputStreamReader;
import java.io.IOException;//used to exception handling
class SuperMarket {
    public static void main(String[] args) throws IOException{
        //system.in-->read raw bytes in keyboard
        //InputStreamReader-->convert byte to character
        //BufferedReader-->efficiently read the multiple lines
        BufferedReader reader =new BufferedReader(new InputStreamReader(System.in));//create BufferedReader to read system.in
        System.out.println("-----SuperMarket Billing System-----");
        System.out.println("Enter product name:");
        String name=reader.readLine();
        System.out.println("Enter per item price:");
        double price=Double.parseDouble(reader.readLine());//converting string into Double
        System.out.println("Enter the quantity:");
        int quantity=Integer.parseInt(reader.readLine());//converting string into integer

        //calculate
        double total=price*quantity;
      //display
        System.out.println("product"+name);
        System.out.println("price:"+price);
        System.out.println("Quantity:"+quantity);
        System.out.println("total:"+total);
        System.out.println("Thank you for visiting our store");
    }
}
