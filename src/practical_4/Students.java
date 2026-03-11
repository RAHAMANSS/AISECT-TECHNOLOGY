package practical_4;
import java.util.Scanner;
public class Students {
    String name;
    int Tamil, English, Math, Science, Social;
    int total;
    int avg;


    Students(String name, int Tamil, int English, int Math, int Science, int Social) {
        this.name = name;
        this.Tamil = Tamil;
        this.English = English;
        this.Math = Math;
        this.Science = Science;
        this.Social = Social;

    }

    void total(){
       this.total =this.Tamil+this.English+this.Math+this.Science+this.Social;
       System.out.println("Total:"+this.total);
    }

    void avg(){
        this.avg=this.total/5;
        System.out.println("average:"+this.avg);
    }

    void grade(){
        int grade=this.avg/10;

        switch(grade){
            case 9:
                System.out.println("O Grade");
                break;
            case 8:
                System.out.println("A+");
                break;
            case 7:
                System.out.println("A");
                break;
            case 6:
                System.out.println("B+");
                break;
            case 5:
                System.out.println("B");
                break;
            default:
                System.out.println("fail");

        }
    }
    void display(){
        total();
        avg();
        grade();
    }

    public static void main(String[] args) {
        // Students std =new Students();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student name:");
        String name = sc.nextLine();

        System.out.println("Tamil Mark:");
        int Tamil = sc.nextInt();

        System.out.println("English Mark:");
        int English = sc.nextInt();

        System.out.println("Math Mark:");
        int Math = sc.nextInt();

        System.out.println("Science Mark:");
        int Science = sc.nextInt();

        System.out.println("Social Mark:");
        int Social = sc.nextInt();

        Students std = new Students(name, Tamil, English, Math, Science, Social);
        std.display();


    }
}
