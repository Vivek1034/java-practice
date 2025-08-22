import java.util.Scanner;

public class _04_printINcreasing {
    public static void printNeg(int n){
        if(n==10)  return;
        System.out.println(n);
        printNeg(n+1);
        
    } 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        printNeg(1);
    }
}
