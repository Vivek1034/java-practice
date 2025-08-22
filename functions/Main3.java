package functions;

class Printer {
    void printMessage() {
        System.out.println("Hello, this is a void method!");
    }
}

public class Main3 {
    public static void main(String[] args) {
        Printer p = new Printer();
        p.printMessage();
    }
}

