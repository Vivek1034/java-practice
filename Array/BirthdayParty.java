// import java.util.Arrays;
// import java.util.Scanner;

// public class BirthdayParty {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int[] arr=new int[n];
//         for(int i=0;i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//         Arrays.sort(arr);
//         int count=1;
//         for(int i=0;i<n-1;i++){
//             if(arr[i]!=arr[i+1]){
//                 count++;
                
//             }
//         }
//         System.out.println(count);
//     }
// }

import java.util.HashSet;
import java.util.Scanner;

public class BirthdayParty{
    public static void main(String[] args) {
        HashSet<Integer> st=new HashSet<>();
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            st.add(arr[i]);
        }
        System.out.println(st.size());
    }
}