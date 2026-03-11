package methods;

public class Constructor {
    public static void main(String args[]){
       Constructor obj=new Constructor();
    }
    Constructor() {   //constructor
        this(6);//calls the parameter constructor
        System.out.println("hello world");
    }
    Constructor(int x){
        System.out.println("java day:"+x);

        }
    }

