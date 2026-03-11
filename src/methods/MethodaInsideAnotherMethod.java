package methods;

public class MethodaInsideAnotherMethod {
    public static void main(String[] args){
        MethodaInsideAnotherMethod obj=new MethodaInsideAnotherMethod(); // create the object
        obj.display(); //call display method

    }
    public void greet(){  //method
        System.out.println("hello world java");
    }
    public void age(){
        System.out.println("Your age is 22");
    }
    public void display (){
        greet(); // calling another method
        System.out.println("hello rahamnan");
        age();
    }

    public static class InstaceAndStaticVariable {
        public static void main(String[] args){
            InstaceAndStaticVariable obj=new InstaceAndStaticVariable();
            int c=obj.a+b;//local variable
            System.out.println("Addtion:" +c);
        }
        int a= 10  ;//instance variable don't access main method its using obj
        static int b=20; //static variable
    }

    public static class MethodWithParameter {
        public static void main(String[] args){
           MethodWithParameter obj = new MethodWithParameter() ;
           obj.name("rahamen",22); // passing the arguments name method
        }
        public void name(String name,int age){
            System.out.println("hello "+ name);
            System.out.println("my age is :"+ age);
        }
    }
}
