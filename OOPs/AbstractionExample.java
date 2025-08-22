
abstract class Vehicle {
    int speed;
    abstract void start();
    void displaySpeed() {
        System.out.println("Speed: " + speed + " km/h");
    }
}
class Car extends Vehicle {
    void start() {
        System.out.println("Car is starting...");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        Car myCar = new Car(); 
        myCar.speed = 60;
        myCar.start();         
        myCar.displaySpeed(); 
    }
}
