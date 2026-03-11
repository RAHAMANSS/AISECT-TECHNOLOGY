package miniprojects;

//private class
public class MakePayment {

    void payment(String name,double amount){//public method access the outside class
        System.out.println("payment processing $"+amount+ " for "+name);
        Status(name);
    }
    private void Status(String name){//private method only access the inside the class
        System.out.println("verified the payment successfully received for "+name);
    }
    public static void main(String[] args){
        MakePayment obj =new MakePayment();
        obj.payment("rahaman",10000);
        obj.payment("bob",500);

    }
}
