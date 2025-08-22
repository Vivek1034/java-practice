import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int target=39;
        int[][] arr=new int[n][m];
        int i=0;
        int j=0;
        for(i=0;i<arr.length;i++){
            for(j=0;j<arr[0].length;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int a=-1;
        int b=-1;
        for(i=0;i<arr.length;i++){
            for(j=0;j<arr[0].length;j++){
                if(arr[i][j]==target){
                    a=i;
                    b=j;
                }
                
            }
        }
        System.out.println(a+","+b);
    }
}
