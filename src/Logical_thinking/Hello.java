package Logical_thinking;

//public class Hello {
//    public static void main(String[] args) throws Exception {
//        for (int i = 1; i <= 5; i++) {
//            for (int j = 4; j >= i; j--) {
//                 System.out.print(" ");
//            }for(int k=1;k<=i;k++) {
//                if (k == 1 || k == i ) {
//                    System.out.print(" *");
//                }else{
//                    System.out.print("  ");
//                }
//            }
//            System.out.println();
//        }
//        for(int i=1;i<=5;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print(" ");
//            }
//            for(int k=5;k>=i;k--){
//                if(k==1||k==5) {
//                    System.out.print(" *");
//                }else{
//                    System.out.print("  ");
//                }
//            }
//            System.out.println();
//        }
//    }
//}

class Engine {
    void start() {
        System.out.println("Engine started...");
    }
}

//class Car {
//    private Engine engine;  // ✅ Car does not create Engine
//
//    // Engine is "injected" via constructor
//    Car(Engine engine) {
//        this.engine = engine;
//    }
//
//    void drive() {
//        engine.start();
//        System.out.println("Car is running...");
//    }
//}
//
//class Main {
//    public static void main(String[] args) {
//        Engine engine = new Engine();   // create Engine outside
//        Car car = new Car(engine);      // inject Engine into Car
//        car.drive();
//    }
//}

