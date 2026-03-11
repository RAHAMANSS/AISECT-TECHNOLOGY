package miniprojects;
import java .util.Scanner;
/*
Ram and Sekar, two college friends, went to Reliance Mall to buy T-Shirts. They saw that 4 T-Shirts cost ₹1000,
and the store offered a 10% discount if they bought all four. Sekar realized that he also had a 2% voucher worth ₹20 from
buying ice-cream earlier, which could be applied to the purchase. After applying the 10% discount, the price became ₹900, and
subtracting the ₹20 voucher brought the final bill to ₹880. Sekar contributed ₹375 in cash along with his ₹20 voucher,
making his total contribution ₹395. Ram had ₹470 in cash, received ₹5 from his mother, and also had ₹10 from the auto driver
to cover any shortage, bringing his total contribution to ₹485. Together, their payments exactly covered the bill of ₹880.
When calculating the fair share, each should pay ₹440. Sekar had paid ₹395, which was ₹45 short, while Ram had paid ₹485,
₹45 more than his fair share. Therefore, Sekar owed Ram ₹45 to balance their contributions, making their final spend equal:
Sekar ₹440 and Ram ₹440. Whether Ram only had money from his mother or also received the extra ₹10 from the auto driver,
the fair split remained the same.

 */
public class Reliance {
    int total_amount;//instance variable
    int sekarTotalAmount;
    int ramTotalAmount;
    Scanner sc= new Scanner(System.in);
    void shoppingMahal(){

        System.out.println("T-shirt");
        int T_shirt=sc.nextInt();
        System.out.println("Enter your discount percentage:");
        int discount=sc.nextInt();
        System.out.println("Enter your voucher gift amount:");
        int voucher=sc.nextInt();
        this.total_amount=T_shirt-(T_shirt*discount)/100-voucher ;  //900
        //this.total_amount=afterDiscount-voucher; //860

        System.out.println("T_shirt:"+T_shirt);
        System.out.println("discount:"+discount+"%");
        System.out.println("After applying discount and voucher code:"+this.total_amount);
        //System.out.println("voucher gift rs.40");

    }

    void sekar(){
        System.out.println("Sekar  amount:");
         this.sekarTotalAmount=sc.nextInt();
        //int sekarVoucher=20;
        //this.sekarTotalAmount=sekarGiveCash; //395
    }
    void ram() {
        System.out.println("Ram  amount:");
        int ramGiveCash = sc.nextInt();
        System.out.println(" ram mother give the cash:");
        int ramMother =sc.nextInt();
        System.out.println("ram auto driver give the cash");
        int ramAuto = sc.nextInt();
        this.ramTotalAmount = ramGiveCash + ramMother + ramAuto; //485
    }
   // void settleUp(){
      //  int fairShare=this.total_amount/2;  //  880/2=440
       // int sekarDelta=this.sekarTotalAmount-fairShare;  // 395-440= -45
      //  int ramDelta=this.ramTotalAmount-fairShare; // 485-440= 45
/*
        if(sekarDelta<0){ // -55<0 --> true
            System.out.println("sekar pay amount:"+fairShare); //440
            System.out.println("saker paid:"+this.sekarTotalAmount); // 395
            System.out.println("saker should pay amount ram:"+(-sekarDelta)); // -(-45)=45
        }else if (ramDelta<0) {
            System.out.println("ram pay amount:"+fairShare);
            System.out.println("ram paid:"+this.ramTotalAmount);
            System.out.println("ram should pay amount sekar:"+(-ramDelta));
        }else{
            System.out.println("its balanced ram and sekar");
        }
    }

 */


    void display(){
        System.out.println("total_amount:"+this.total_amount);
        System.out.println("Sekar Total Amount:"+this.sekarTotalAmount);
        System.out.println("Ram Total Amount:"+this.ramTotalAmount);

        if(total_amount==sekarTotalAmount+ramTotalAmount){

            System.out.println("Thank you for purchase");
        }else{
            System.out.println("insufficient amount");
        }
    }

    public static void main(String[] args){
        Reliance ob=new Reliance();
        ob.shoppingMahal();
        ob.sekar();
        ob.ram();
        ob.display();
        //ob.settleUp();


    }
}
