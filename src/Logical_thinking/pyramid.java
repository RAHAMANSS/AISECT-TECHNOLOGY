package Logical_thinking;

public class pyramid {
    public static void main(String[] args)throws Exception {
        for (int i = 1; i <= 5; i++) {
            for(int j=4;j>=i;j--){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                Thread.sleep(100);
                System.out.print(" *");
            }
            System.out.println();
        }

        //System.out.println("diamond pyramid");
        for(int i=1;i<=4;i++){
            for(int j=1;j<=i;j++){
                System.out.print(" ");
            }
            for(int k=4;k>=i;k--){
                Thread.sleep(500);
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}