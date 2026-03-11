package methods;

public class MethodFromAnotherClass {
    public static void main(String[] args){
        MethodFromAnotherClass obj1 = new MethodFromAnotherClass();
        example obj2 = new example();
        obj1.animals();
        obj2.birds(); // call the another class method

    }
    public void animals(){
        System.out.println("deer");
    }
}
class example {

    public void birds(){
        System.out.println("peacock");
    }
}