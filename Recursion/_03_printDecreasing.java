import java.util.Scanner;

public class _03_printDecreasing {
    public static void printNeg(int n){
        if(n==0)  return;
        System.out.println(n);
        printNeg(n-1);
        
    } 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        printNeg(n);
    }
}
