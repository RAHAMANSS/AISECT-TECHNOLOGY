public class BankingSystem {
    public static void main(String[] args) {
    Bank.ShowBankRules();//calling static method without creating object
    BankAccount obj1=new BankAccount( "Rahaman",1000);//create the object in BankAccount class
    BankAccount obj2=new BankAccount( "wahab",500);
    obj1.Deposit(300);
    obj1.withdraw(100);
    obj2.Deposit(300);
    obj2.withdraw(100);

    }
}
class Bank {
    static void ShowBankRules() {  //using static method
        System.out.println("--welcome java bank--");
        System.out.println("1.minimum balance maintains $500");
        System.out.println("2.Atm withdraw per day $1000 only");
        System.out.println("3.annual interest 4%\n ");
    }
}
class BankAccount{
    String AccountHolder;//variable declaration
    double balance; //variable declaration

    BankAccount(String name,double initialize_balance){ //constructor passing the arguments
        AccountHolder=name; //assign the values
        balance=initialize_balance;
    }
    void Deposit(double amount){ // non_static method create the object in main method
        balance+=amount;
        System.out.println("Account Holder Name:"+AccountHolder+"\nDeposit Amount:$"+amount);
        System.out.println("Your account balance:$"+balance);
    }
    void withdraw(double withdraw_amount){
        if(balance>=withdraw_amount){
          balance-=withdraw_amount;
          System.out.println("Account Holder Name:"+AccountHolder+"\nWithdraw amount:$"+withdraw_amount);
          System.out.println("Your account balance:$"+balance);
        }
        else{
            System.out.println("INSUFFICIENT BALANCE AMOUNT:$"+balance);
        }
    }
}