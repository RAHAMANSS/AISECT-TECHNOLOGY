package Logical_thinking;

public class InterestCalculator {
    void cal() {
        double amount = 15000;
        double interest = 12;
        int year = 1;

       //yearly interest calculation
        double yearlyInterest= (amount*interest*year/100);
        System.out.println("yearly interest:"+yearlyInterest);

        //total amount
        double totalAmount= amount+yearlyInterest;
        System.out.println("Total amount:"+totalAmount);

        //monthly interest
        double monthlyInterest= yearlyInterest/12;
        System.out.println("monthly interest:"+monthlyInterest);

        //monthly pay amount
        double MonthlyTotalAmount= amount/12 + yearlyInterest/12;
        System.out.println("monthly pay amount:"+MonthlyTotalAmount);
    }

    public static  void main(String[] args){
        InterestCalculator ob =new InterestCalculator();
        ob.cal();

    }
}
