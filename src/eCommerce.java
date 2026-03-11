import java.lang.reflect.Array;
import java.util.ArrayList;//import arraylist to store multiple product list
import java.util.List;
import java.util.Scanner;//import scanner taking the user input
public class eCommerce {
     String name;
     int id;
     double price;
     int warranty;

     eCommerce(String name,int id,double price,int warranty){//constructor with parameter to initialize the product details
         this.name=name;
         this.id=id;
         this.price=price;
         this.warranty=warranty;
     }

    void display() {//method
        System.out.println("product name:" + name);
        System.out.println("product id:" + id);
        System.out.println("price:" + price);
        System.out.println("product warranty:" + warranty);
    }

    static void eCommerceInfo() {//can be called without creating object
        System.out.println("-----Welcome to java eCommerce-----");


}
public static void main(String[] args){ //main method
         Scanner sc=new Scanner(System.in); // scanner creating an object for user read the input
         eCommerceInfo();//call to static method
         List<eCommerce> products=new ArrayList<>();//create the list to store multiple products objects

    //input user
    System.out.println("Enter number of products: ");
    int product_count=sc.nextInt();//read the number of product from the user
    sc.nextLine();//moving to next line

    for(int i=1;i<=product_count;i++){ //Loop to read product details from the user
        System.out.println("Enter number of product:"+i);
        System.out.println("product name:");
        String name=sc.nextLine();
        System.out.println("product id:");
        int id =Integer.parseInt(sc.nextLine()); //convert Sting into Integer
        System.out.println("product price:");
        double price =Double.parseDouble(sc.nextLine());
        System.out.println("product warranty:");
        int warranty =Integer.parseInt(sc.nextLine());

    products.add(new eCommerce(name,id,price,warranty));//add the product details objects
    }
   System.out.println("---Products Records---");
    for(eCommerce e:products){//loop through the  product details and display
        e.display();
    }
}
}
