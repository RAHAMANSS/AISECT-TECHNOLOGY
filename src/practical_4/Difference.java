package practical_4;

public class Difference {

    /*
🔹 Types of Scope in Java
1. Local Scope
2. Instance / Object Scope
3. Static / Class Scope
4. Block Scope
5. Method / Parameter Scope
     */

    String name; //instance variable

    //1. local scope only access the inside the method
    void hello() {
        int num = 100;
        System.out.println(num);
    }

    //2.instance --> access the class inside and method outside
    void instance(String name) {
        this.name = name;
        System.out.println("Your name is:" + this.name);
    }

    // 3. static method or variable --> without create the object and using static key word

    static void method() { // static method
        System.out.println("hello");
    }

    void interest(double gold_lone_amount) {
        {
            int interest = (int) ((int) gold_lone_amount * 0.05);
            System.out.println(interest);
        }

    }


    public static void main(String[] args) {
        Difference obj = new Difference();
        //  obj.hello();
        obj.instance("rahaman");
        obj.hello();
        method();
        obj.interest(100000);

    }
}
        /*
🔹 Explanation
1. Old Way (8/11)
Must check type → then manually cast → then use.

2. New Way (17)
Check + auto-cast in one step using instanceof Type variableName
 */
        //manually cast //old method
        /*
        Object obj= "hello";
        if(obj instanceof String){
            String str=(String) obj;
            System.out.println(str.length());

        }

        // new method// easy way to type casting and code less
        if(obj instanceof String str){
            System.out.println(str.length());

            */


