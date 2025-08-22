import java.util.*;
public class MazePath{
    public static int maze(int r,int c,int m,int n){
        if(r==m || c==n) return 1;
        if(r>m || c>n) return 0;
        int rightWays=maze(r,c+1,m,n);
        int downWays=maze(r+1,c,m,n);
        return rightWays+downWays;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        System.out.println(maze(1,1,m,n)); 
    }
}