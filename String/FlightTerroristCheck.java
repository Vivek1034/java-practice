import java.util.Scanner;

public class FlightTerroristCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int r = scanner.nextInt();
        int c = scanner.nextInt();
        int[][] passengers = new int[r][c];
        
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                passengers[i][j] = scanner.nextInt();
            }
        }
        
        int count = 0;
        int sum=0;
        
        for (int i = 0; i < r; i++) {
            
            for (int j = 0; j < c; j++) {
                sum+=passengers[i][j];
            }
        }
        int x=sum/(r*c);
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if(passengers[i][j]>=x){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
