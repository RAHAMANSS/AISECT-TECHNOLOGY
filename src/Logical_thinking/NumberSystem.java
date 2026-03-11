package Logical_thinking;
//
public class NumberSystem {
//
//    void reverseNumber() {
//        int num = 1234;
//        int rev = 0;
//        while (num > 0) {
//            int digit = num % 10;
//            rev = rev * 10 + digit;
//            num /= 10;
//
//        }
//        System.out.println(rev);
//    }
//
//    void armstrong() {
//        int num = 153;
//        int arms = 0;
//        int original = num;
//        while (num > 0) {
//            int digit = num % 10;
//            arms += digit * digit * digit;
//            num /= 10;
//
//        }
//        if (original == arms) {
//            System.out.println("armstrong number");
//        } else {
//            System.out.println("Not armstrong number");
//        }
//    }
//
//    void factorial() {
//        int num = 5;
//        int fact = 1;
//        for (int i = 1; i <= num; i++) {
//            fact *= i;
//        }
//        System.out.println(fact);
//    }
//
//    void fibo() {
//        int first = 0;
//        int second = 1;
//        int next = 0;
//        int num = 6;
//        for (int i = 1; i <= num; i++) {
//            next = first + second;
//            first = second;
//            second = next;
//
//        }
//        System.out.println(next);
//    }
//
//    void sumOfDigit() {
//        int num = 1234;
//        int sum = 0;
//
//        while (num > 0) {
//            int digit = num % 10;
//            sum += digit;
//            num /= 10;
//        }
//        System.out.println(sum);
//    }
//
//    void digitCount() {
//        int count = 0;
//        int num = 100000000;
//
//        while (num > 0) {
//            int dig = num % 10;
//            num /= 10;
//            count++;
//        }
//        System.out.println(count);
//    }
//
//    void primeNumber() {
//        int num = 5;
//        boolean flag;
//
//
//        if (num % 2 == 0 || num % 3 == 0) {
//            flag = false;
//        } else {
//            flag = true;
//
//        }
//        if (flag == true) {
//            System.out.println("prime");
//        } else {
//            System.out.println("not prime");
//        }
//    }
//
//    void evenSum() {
//
//                int sum=0;
//                int result=0;
//                String num = "12342";
//                for (int i=0; i<num.length();i++){
//                    sum=num.charAt(i)-'0';
//                    if(i%2 == 0 ){
//                        result+=sum;
//                    }
//                    System.out.println(result);
//                }
//                //System.out.println(result);
//
//
//
//        }
//
//        }
//
//
//    void lastDigitSub() {
//        int num = 1234;
//        while (num > 0) {
//        int digit = num % 10;
//        num /= 10;
//        num -= digit;
//        break;
//    }
//System.out.println(num);
//}
//
//
    void arr(){
        int[] a={1,2,3,4,5};
        int sum=0;
        for(int i=0;i<a.length;i++){
            if(i%2!=0){
                sum+=a[i];
                System.out.println(sum);
            }

        }
        System.out.println(sum);
    }

//    void bikes{
//        String[] bikes={"hero honda","shine","TVS","Electric bike"};
//        for(int i=0;i<bikes.length;i++){
//            if(i%2==0){
//              System.out.println(bikes[i]);
//            }
//
//        }
//    }

    public static void main(String[] args){
        NumberSystem ob=new NumberSystem();
//        //ob.reverseNumber();
//        //ob.armstrong();
//        //ob.factorial();
//       // ob.fibo();
//        //ob.sumOfDigit();
//       // ob.digitCount();
//       // ob.primeNumber();
//       // ob.lastDigitSub();
//        ob.everSum();
        ob.arr();
        ob.bikes();
    }

    private void bikes() {
    }

//
//
}