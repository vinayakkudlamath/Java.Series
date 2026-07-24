public class abstraction {
    abstract class vehicle {
        abstract void start();
        abstract void accelerate();
        abstract void stopBrake();
    }
        class bike extends vehicle {
          
            void start() {
                System.out.println("Bike is starting");
            }
            void accelerate() {
                System.out.println("Bike is accelerating");
            }
            void stopBrake() {
                System.out.println("Bike is braking");
            }
        }

        class car extends vehicle {
           
            void start() {
                System.out.println("Car is starting");
            }
            void accelerate() {
                System.out.println("Car is accelerating");
            }
            void stopBrake() {
                System.out.println("Car is braking");
            }
    }
    public static void main(String[] args) {
        abstraction obj = new abstraction();
        vehicle bike = obj.new bike();
        bike.start();
        bike.accelerate();
        bike.stopBrake();

        vehicle car = obj.new car();
        car.start();
        car.accelerate();
        car.stopBrake();
    }
   
}


