package miniprojects;

//method in return value
public class ShoppingCard {
    double calculate_total(double price,double quantity){//double variable use(decimal)
        double total=price*quantity;
        return total;
    }
    double discount_amount(double total,double discount_persent){
        double discount_amount= total * (discount_persent/100);
        return total-discount_amount;
    }

    public static void main(String[] Args){
        ShoppingCard obj=new ShoppingCard();
        double total_amount=obj.calculate_total(100,3);//call the return value
        System.out.println("total:"+total_amount);
        double discount=obj.discount_amount(total_amount,20);//call the return value
        System.out.println("price after discount:"+discount);
    }
}
