
class Bicycle {
    int gears;
    int speed;
    public Bicycle(int gears, int speed) {
        this.gears = gears;
        this.speed = speed;
    }
    public void display() {
        System.out.println("Gears: " + gears + ", Speed: " + speed + " km/h");
    }
}
// derived class


class MountainBike extends Bicycle {
    int seatHeight;
    public MountainBike(int gears, int speed, int seatHeight) {
        super(gears, speed); 
        this.seatHeight = seatHeight;
    }
    public void display() {
        super.display();
        System.out.println("Seat Height: " + seatHeight + " inches");
    }
}

public class Test {
    public static void main(String[] args) {
        MountainBike myBike = new MountainBike(5, 25, 10);
        System.out.println("Mountain Bike Details:");
        myBike.display();
    }
}
