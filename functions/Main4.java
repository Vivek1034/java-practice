class Car {
    String brand;

    Car(String brand) {
        this.brand = brand;
    }
    void display() {
        System.out.println("Car brand: " + brand);
    }
}
public class Main4 {
    public static void main(String[] args) {
        Car myCar = new Car("Tesla");      
        myCar.display();
    }
}
