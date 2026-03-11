package practical_4;

public class JumpReturnStatement {

    static void greet(){    // void method without arguments (static)
        System.out.println("hello");
        return;//optional
    }

    static void checkAge(int age){// void method ,withParameter, and using static keyword
        if(18>age){
            System.out.println("too young");
            return;//optional
        }else{
            System.out.println("welcome");
            return;//optional
        }
    }

    static int getNumber(){
        return 22;// return type
    }

    int cube(int n){
        return n*n*n;
    }

    static int square(int n){
        return n*n;
    }


    public static void main(String[] args){
        JumpReturnStatement ob=new JumpReturnStatement();
        greet();

        checkAge(19);

        int number=getNumber(); //call return static method
        System.out.println(number);

        int cube=ob.cube(3);
        System.out.println(cube);

        int square=square(3);
        System.out.println(square);

    }
}
