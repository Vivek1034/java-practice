import java.util.Scanner;
public class FindIndex {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        int target=sc.nextInt();
        int index=-1;
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                index=i;
                found=true;
                break;
            }
        }
        if(found)
            System.out.println("Element found at index:"+index);
        else
            System.out.println("Element not found");
        
    }
}
