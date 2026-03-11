package Logical_thinking;

public class RightAngledTriangled {
    public static void main(String[] args){
        for(int i=1;i<=5;i++){//print the outer loop
            for(int j=1;j<=i;j++){//print the inner loop
                System.out.print("*");
            }
            System.out.println();//moving to next line
        }
    }
}
