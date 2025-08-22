import java.util.Scanner;
public class SortZeroOneTwo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        // int[] arr={0,1,2,0,1,2,0,1,2,0,1,2};
        int noofzero=0;
        int noofone=0;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                noofzero++;
            }
            if(arr[i]==1){
                noofone++;
            }
        }
        for(int i=0;i<n;i++){
            if(i<noofzero){
                arr[i]=0;
            }
            else if(i<noofzero+noofone){
                arr[i]=1;
            }
            else{
                arr[i]=2;
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
