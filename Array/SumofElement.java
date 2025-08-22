import java.util.Scanner;
public class SumofElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            System.out.print(arr[i]+" ");
        }
        int sum=0;
        for(int j=0;j<n;j++){
            sum+=arr[j];
            
        }
        System.out.println();
        System.out.println(sum);
        System.out.println("average:"+(sum/n));
    }
}
