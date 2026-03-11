package miniprojects;
/*
Arithmetic Operators
✅ Assignment Operators
✅ Relational Operators
✅ Logical Operators
✅ Unary Operators
✅ Ternary Operator
✅ Bitwise Operators
✅ Shift Operators

 */

public class Bank {

    //java program : banking system with all operators

    String name;
    int accountNumber;
    double balance;

    //constructor
    Bank(String name,int accountNumber,double balance){
        this.name=name;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }

    //assignment and arithmetic operator

    void deposit(int amount){//method with parameter
        balance=amount+balance;
        System.out.println("deposited amount"+amount + "| new balance:"+balance);
    }

    //relational ,logical, ternary

    void withdraw(double amount){
        if(amount>0 && balance>=amount){
            balance-=amount; // assignment operator
            System.out.println("Withdraw amount:"+amount +"| new balance:"+balance);
        }else {
            //ternary operator
            String msg= (amount>balance ) ? "insufficient balance": "invalid withdraw amount";
            System.out.println(msg);
        }
    }
     // display account details
    void display(){
        System.out.println("Account holder:"+name);
        System.out.println("account number:"+accountNumber);
        System.out.println("Balance:"+balance);
    }

    void accountSecurity(){
        int pin=1234;
        int key=9999;

        int encrypted=pin^key;  // using XOR bitwise operator
        int decrypted=encrypted^key;//again using bitwise operator

        System.out.println("encrypted:"+encrypted);
        System.out.println("Decrypted:"+decrypted);

        //shift operator <<,>>

        int accessLevel=2 ;// 2 in binary is 10

        System.out.println("Access level is:"+accessLevel);
        System.out.println("left shift:"+(accessLevel<<1));
        System.out.println("right shift:"+(accessLevel>>1));
    }

    public static void main(String[] args){
        Bank obj=new Bank("rahaman",1234,10000);

        //unary operator
        int transaction=0;
        transaction++;
        System.out.println("transaction count:"+transaction);

        //perform banking operator

        obj.deposit(1000);
        obj.withdraw(5000);
        obj.accountSecurity();
    }
}
