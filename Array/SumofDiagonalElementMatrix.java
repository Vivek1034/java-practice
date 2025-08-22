import java.util.Scanner;
public class SumofDiagonalElementMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[][] matrix = new int[n][n];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        int sum = 0;
        int sum2 = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];
            sum2 += matrix[i][matrix.length - 1 - i];
        }
        System.out.println(sum);   
        System.out.println(sum2);    
    }
}
