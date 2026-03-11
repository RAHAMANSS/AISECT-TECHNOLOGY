package uniqTechnology;

 //aggregation relationship
 //composition relationship

public class HasRelationship {

    class Student{
        Details stu;
        Student (Details stu){
            this.stu=stu; //inject in details in student
        }
        void show(){
            stu.studentInfo();
        }
    }
    class Details{
        void studentInfo(){
            String name="rahaman";
            String state="Tamil nadu";
            String country="India";
            System.out.println("student name:"+name);
            System.out.println("Student location:"+state);
            System.out.println("Student country:"+country);

        }
    }
    public static void main(String[] args){
        HasRelationship ob=new HasRelationship();
        Details ob1=ob.new Details();
        Student ob2=ob.new Student(ob1);
        ob2.show();
    }
}
/*
    class Library{
        Books bookob;
        void collectionOfBooks(Books bookob){
            this.bookob=bookob;
            System.out.println("Book1:"+this.bookob.book1);
            System.out.println("Book1:"+this.bookob.book2);

        }
    }
    class Books{
        String book1;
        String book2;
        Books(String book1,String book2){
            this.book1=book1;
            this.book2=book2;

            System.out.println("Book 1:"+this.book1);
            System.out.println("Book1:"+this.book2);

        }
    }

        public static void main(String[] args) {
            HasRelationship ob3=new HasRelationship();
            Books ob = ob3.new Books("tamil", "english");
            Library ob1 =ob3. new Library();
            ob1.collectionOfBooks(ob);

    }


class engine{
    void start(){
        System.out.println("engine is started.....");
    }
}
    class car{
        engine engineob; //has a engine aggregation

        car(engine engineob){  //constructor
            this.engineob=engineob; //inject in engine into the car
        }

        void drive(){
           engineob.start();
           System.out.println("car is diving....");
        }
}

public static void main(String[] args){
        HasRelationship ob=new HasRelationship();
        engine ob1=ob.new engine();
        car ob2=ob.new car(ob1);
        ob2.drive();

}
/*




 */