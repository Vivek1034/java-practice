package functions;

class Car {
    String brand;
    int speed;
    Car(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    void showDetails() {
        System.out.println("Brand: " + brand + ", Speed: " + speed);
    }
}
public class Main {
    public static void main(String[] args) {
        Car myCar = new Car("Tesla", 200);
        myCar.showDetails();
    }
}
