package miniprojects;

//one method from another method
public class Restaurant {
    void TakeOrder(String item,int quantity){
        System.out.println("taking_order:"+"1.item:"+item+" 2.quantity:"+quantity);
        PrepareOrder(item,quantity);//calling another method
    }
    void PrepareOrder(String item,int quantity){
        System.out.println("preparing:"+"1.item:"+item+" 2.quantity:"+quantity);
    }
    public static void main(String[] args){
        Restaurant obj=new Restaurant();
        obj.TakeOrder("Bergar",2);
        obj.TakeOrder("pizza",1);
    }
}
