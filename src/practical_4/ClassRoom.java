package practical_4;
// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Person {
     void person(){
         System.out.println("hello Student");
     }
}

class Student extends Person{
    void study(){
        System.out.println("GoodMorning teacher ");
    }
    void homework(){
        System.out.println("homework");
    }
}

class Teacher extends Person{
    void teacher(){
        System.out.println("GoodMorning student sitdown!");
    }
}

public class ClassRoom{
    public static void main(String[] args){
        // Person p=new Student();
        Person p=new Person();
         p. person();
        if(p instanceof Student){
            ((Student) p) .study();
            ((Student) p) .homework();
        }else if(p instanceof Teacher){
            ((Teacher) p) .teacher();
        }
    }
}
