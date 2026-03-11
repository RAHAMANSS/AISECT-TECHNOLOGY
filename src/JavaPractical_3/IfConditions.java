package JavaPractical_3;
import java .util.Scanner;

public class IfConditions {

    void licence(int age){//method with parameter
        if(age>18){
            System.out.println("you eligible to apply for a driving licence");
        }
    }

    void fever(int temp){
        if(temp>100){
            System.out.println("you may have fever");
        }
    }

    void fuelCheck(int check){
        if(check<10){
            System.out.println("warning!your car fuel is less");
        }
    }

     void smartFridge(Boolean door){
        if(door){
            System.out.println("triggered sound alarm");
        }
    }

    public static void main(String[] args){
        IfConditions ob=new IfConditions();//
        Scanner sc=new Scanner(System.in);

        //licence
        System.out.println("Enter your age:");
        int age=sc.nextInt();//get integer value
        ob.licence(age);//pass the input the method

        //fever
        System.out.println("enter your body temperature");
        int temp=sc.nextInt();
        ob.fever(temp);

        //fuel
        System.out.println("enter your fuel percentage :");
        int check=sc.nextInt();
        ob.fuelCheck(check);

        //smartFridge
        System.out.println("Enter fridge open or not (true/false):");
        boolean door=sc.nextBoolean();
        ob.smartFridge(door);

    }
}
