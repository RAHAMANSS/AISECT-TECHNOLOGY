package JavaPractical_3;
import java.util.Scanner;

public class SwitchCase {
    //menu card
    String item;
    void menuCard(int choice){
        switch(choice){
            case 1: this.item="Pizza" ;break;
            case 2: this.item="Burger";break;
            case 3: this.item="Samosa";break;
            case 4: this.item="juice" ;break;
            case 5: this.item="biryani";break;
            default:this.item="invalid items";break;
        }
        System.out.println("you order the item is :"+this.item);
    }

    //calender app
    String day;
    void calenderApp(int choice1){
        switch(choice1){
            case 1:this.day="monday";break;
            case 2:this.day="tuesday";break;
            case 3:this.day="wednesday";break;
            case 4:this.day="thursday";break;
            case 5:this.day="friday";break;
            case 6:this.day="saturday";break;
            case 7:this.day="sunday";break;
            default:this.day="invalid day";
        }
        System.out.println("you select the date is:"+this.day);
    }

    //mobile recharge system
    String planType;
    void mobileRechargeSystem(int choice2){
        switch(choice2){
            case 1:this.planType="data pack";break;
            case 2:this.planType="talkTime pack";break;
            case 3:this.planType="combo pack";break;
            default:this.planType="invalid pack";
        }
        System.out.println("you select the recharge plan type:"+this.planType);
    }
    //Tv remote program
    String program;
    void tvRemoteProgram(int choice3){
        switch(choice3){
            case 1:this.program="news";break;
            case 2:this.program="sports";break;
            case 3:this.program="kids channel";break;
            case 4:this.program="serial";break;
            default:this.program="invalid pack";
        }
        System.out.println("you select the tv program name is:"+this.program);
    }

    //music app
    String music;
    void musicApp(int choice4){
        switch(choice4){
            case 1:this.music="classic";break;
            case 2:this.music="pop";break;
            case 3:this.music="rock";break;
            case 4:this.music="jazz";break;
            default:this.music="invalid music";
        }
        System.out.println("start play list:"+this.music);
    }

    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        SwitchCase ob =new SwitchCase();

        //menu card
        System.out.println("enter your menu items(1-5):");
        int choice=sc.nextInt();
        ob.menuCard(choice);

        //calender app
        System.out.println("enter the day(1-7):");
        int choice1=sc.nextInt();
        ob.calenderApp(choice1);

        //recharge plan type
        System.out.println("enter your recharge plan type(1-3)");
        int choice2=sc.nextInt();
        ob.mobileRechargeSystem(choice2);

        //tv programs
        System.out.println("enter tv program channel is(1-4):");
        int choice3=sc.nextInt();
        ob.tvRemoteProgram(choice3);

        //music app
        System.out.println("enter play list(1-4):");
        int choice4=sc.nextInt();
        ob.musicApp(choice4);
    }
}

