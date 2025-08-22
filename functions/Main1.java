package functions;

class MathUtils {
    int add(int a, int b) {
        return a + b; // Returning an integer value
    }
}

public class Main1 {
    public static void main(String[] args) {
        MathUtils math = new MathUtils();
        int sum = math.add(5, 10);
        System.out.println("Sum: " + sum);
    }
}
