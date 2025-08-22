
class Parent {
    void display() {
        System.out.println("This is the Parent class.");
    }
}
class Child extends Parent {
    void show() {
        System.out.println("This is the Child class.");
    }
}
class Grandchild extends Child {
    void get() {
        System.out.println("This is the Grandchild class.");
    }
}
public class MultipleInheritance {
    public static void main(String[] args) {
        Grandchild obj = new Grandchild();
        obj.display(); 
        obj.show(); 
        obj.get(); 
    }
}

