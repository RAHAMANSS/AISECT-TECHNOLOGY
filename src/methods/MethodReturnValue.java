package methods;

public class MethodReturnValue {

    public static void main(String[] args) {
        MethodReturnValue obj=new MethodReturnValue(); //crate the object
        int sum=obj.add(5,5);//passes the value in method add(5,5)
        System.out.println("sum:"+sum);
        String name=obj.name("rahaman");//passes the value in method name("rahaman")
        System.out.println("name:"+name);

    }
    public int add(int a,int b){  //arguments passes the a and b
        return a+b;
        }
    public String name(String value){
         return value;
    }


}

