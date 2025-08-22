public class PerfectNumberFinder {
    public static void main(String[] args) {
        System.out.println("Perfect numbers between 1 and 10000 are:");
        for (int num = 1; num <= 10000; num++) {
            if (isPerfect(num)) {
                System.out.println(num);
            }
        }
    }
    public static boolean isPerfect(int number) {
        int sum = 0;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum == number;
    }
}
