package methods;

//method with parameter
public class GreetingService {
    void greet_customer(String name,String timeofday){
        System.out.println("good"+timeofday+","+name+" welcome to java_cafe");
    }
    void Order(String item,int quantity,double amount){
        System.out.println("item name:"+item+","+"quantity:"+quantity+","+"total amount:$"+amount);
    }
    public static void main(String[] args){
        GreetingService service=new GreetingService();
        service.greet_customer("rahaman","mornig");
        service.Order("tea",1,2);
        service.greet_customer("santhosh","evening");
        service.Order("coffee",1,3);
        service.greet_customer("meharaj","afternoon");
        service.Order("samosa",4,5);
    }
}