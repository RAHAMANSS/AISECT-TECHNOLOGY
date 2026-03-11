package methods;

//constructor with this keyword
public class Product {
    String name;
    double price;
    String category;
    int size;
    Product(String name,double price){
         this(name,price,"genderal",1);//calling another constructor
         System.out.println("Two parameter constructor");
    }
    Product(String name,double price,String category,int size){
        this.name=name;//value assign the class product using this keyword
        this.price=price;
        this.category=category;
        this.size=size;


        System.out.println("three parameter constructor");
    }
    void ShowDetails(){
        System.out.println("product:"+name+"\n"+"price:$"+price+"\n"+"category:"+category+"\n"+"size:"+size);
    }
}
class ThisConstructor{
    public static void main(String[] args){
        Product p1=new Product("laptop",100);//passing the arguments in parameter
        p1.ShowDetails();//call the method
        Product p2=new Product("shoe",30,"fashion",2);//create the another object constructor 2
        p2.ShowDetails();

    }
}