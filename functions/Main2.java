package functions;

class Demo {
    void checkNumber(int num) {
        if (num < 0) {
            System.out.println("Negative number, exiting method...");
            return ; // Exits the method early
        }
        System.out.println("Number is positive: " + num);
    }
}

public class Main2 {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.checkNumber(-5);  // Early exit
        obj.checkNumber(10);  // Continues execution
    }
}
