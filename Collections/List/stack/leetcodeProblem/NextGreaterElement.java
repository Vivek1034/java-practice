//import java.util.Stack;
//import java.util.Arrays;

// class Solution {
//     public static long[] nextLargerElement(int n, long[] arr) {
//         long[] output = new long[n];
//         output[n - 1] = -1;
//         Stack<Long> st = new Stack<>();
//         st.push(arr[n - 1]);
//         for (int i = n - 2; i >= 0; i--) {
//             while (!st.isEmpty() && st.peek() <= arr[i])
//                 st.pop();
//             output[i] = st.isEmpty() ? -1 : st.peek();
//             st.push(arr[i]);
//         }
//         return output;
//     }
// }

// public class NextGreaterElement {
//     public static void main(String[] args) {
//         long[] arr = {4, 5, 2, 25, 7, 8};
//         int n = arr.length;
//         long[] result = Solution.nextLargerElement(n, arr);

//         // Print the result
//         System.out.println("Next Greater Elements: " + Arrays.toString(result));
//     }
// }


// method 2


public class NextGreaterElement {
    public static void main(String[] args) {
        int[] arr={1,3,2,1,8,6,4};
        int[] res=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            res[i]=-1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>arr[i]){
                    res[i]=arr[j];
                    break;
                }
            }
        }
        for(int k=0;k<arr.length;k++){
            System.out.print(arr[k]+" ");
        }
        System.out.println();
        for(int k=0;k<arr.length;k++){
            System.out.print(res[k]+" ");
        }
    }
}