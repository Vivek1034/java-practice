import java.util.Scanner;

public class MovieSelection {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read number of movies
        int n = scanner.nextInt();
        int[] lengths = new int[n];
        int[] ratings = new int[n];

        // Read movie lengths
        for (int i = 0; i < n; i++) {
            lengths[i] = scanner.nextInt();
        }

        // Read movie ratings
        for (int i = 0; i < n; i++) {
            ratings[i] = scanner.nextInt();
        }

        scanner.close();

        // Finding the best movie index
        int bestIndex = 0;
        int maxValue = lengths[0] * ratings[0]; // li * ri
        int maxRating = ratings[0];

        for (int i = 0; i < n; i++) {
            int value = lengths[i] * ratings[i];

            // Compare based on li * ri, then ri, then index
            if (value > maxValue || (value == maxValue && ratings[i] > maxRating)) {
                bestIndex = i;
                maxValue = value;
                maxRating = ratings[i];
            }
        }

        // Output the 0-based index
        System.out.println(bestIndex );
    }
}
