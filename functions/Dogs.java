package functions;

class Dog {
    String name;
    String color;
    Dog(String name, String color) {
        this.name = name;
        this.color = color;
    }
    void display() {
        System.out.println("Name: " + name + ", Color: " + color);
    }
}

public class Dogs {
    public static void main(String[] args) {
        Dog myDog = new Dog("Buddy", "Black");
        myDog.display();
    }
}
