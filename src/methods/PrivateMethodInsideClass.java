package methods;

public class PrivateMethodInsideClass {
    public static void main(String[] args){
        PrivateMethodInsideClass obj = new PrivateMethodInsideClass();
        obj.bank();//call the method name bank
    }
    private void account1(String name, long account_number){ //private parameters passes the arguments values
        System.out.println("account holder name :"+name);
        System.out.println("account number:"+account_number);
    }
    public void bank(){
        account1("rahaman",214534634);//inside access the private method
    }
}
