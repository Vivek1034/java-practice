import java.util.Scanner;

public class DivisibleByNine {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

      
        System.out.print("Enter a number to check if it is divisible by 9: ");
        int number = scanner.nextInt();

    
        if (number % 9 == 0) {
            System.out.println(number + " is divisible by 9.");
        } else {
            System.out.println(number + " is not divisible by 9.");
        }


        int sum = 0;
        for (int i = 100; i <= 200; i++) {
            if (i % 9 == 0) {
                sum += i;
            }
        }

       
        System.out.println("The sum of integers between 100 and 200 divisible by 9 is: " + sum);

       
    }
}