class Person {
    private String name = "John"; // Private variable

    private void showName() { // Private method
        System.out.println("Name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Person p = new Person();
        // System.out.println(p.name); // ❌ Error (Cannot access private variable)
        // p.showName(); // ❌ Error (Cannot access private method)
    }
}
