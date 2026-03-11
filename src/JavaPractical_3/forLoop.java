package JavaPractical_3;

public class forLoop {
    void tables(){
        int number=10;
        for(int i=1;i<=number;i++){
            System.out.println(5+"*"+i+"="+i*5);
        }
    }

    void evenNumbers(){
        int num=100;
        for(int i=1;i<=num;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
    }

    void factorialNumber(){
        int num =5;
        int fact=1;
        for(int i=1;i<=num;i++){
            fact*=i;
        }
        System.out.println(fact);
    }

    void rollNumbers(){
        int num=60;
        for(int i=1;i<=num;i++){
            System.out.println("Roll number:"+i);
        }
    }

    public static void main(String [] args){
        forLoop ob=new forLoop();
       // ob.tables();
        // ob.evenNumbers();
       // ob.factorialNumber();
        ob.rollNumbers();
    }
}
