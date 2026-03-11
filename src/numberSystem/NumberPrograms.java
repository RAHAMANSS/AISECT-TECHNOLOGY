package numberSystem;

public  class NumberPrograms {

    //reverse number
    static void reverseNumber(){
        int num=12345;
        int digit=0;
        int rev=0;
        while(num>0){
            digit=num%10;
            rev=rev*10+digit;
            num/=10;

        }
        System.out.println(rev);
    }

    //armstrong number
    static void armstrong(){

        int num=153;
        int original=num;
        int arm=0;
        while(num>0){
           int dig=num%10;
            arm+=dig*dig*dig;
            num/=10;
        }
        if(arm==original){
            System.out.println( "armstrong number");
        }
        else{
            System.out.println( "not armstong number");
        }
    }

    void fact(){
        int num=5;
        int fact=1;
        for(int i=1;i<=5;i++){
            fact*=i;

        }
        System.out.println(fact);
    }






    public static void main(String[] args){
        reverseNumber();
        NumberPrograms ob=new NumberPrograms();
        ob.armstrong();
        ob.fact();


    }

}