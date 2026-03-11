package methods;

public class ThisKeywords {
    public static void main(String args[]){
        ThisKeywords obj=new ThisKeywords();
        obj.method1();

    }
    public void method1(){
        System.out.println("Hello Rahaman!");
        this.method2();//using the this keywords call the method 2


    }
    public void method2(){
        System.out.println("what are you doing rahaman?");
    }
}
