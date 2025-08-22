import java.util.Stack;
// public class PreviousGreaterElement {
//     public static void prevGreater(int[] arr,int n) {
//         Stack<Integer> st = new Stack<>();
//         st.push(arr[0]);
//         System.out.print("-1"+" ");
//         for (int i = 1; i< n; i++) {
//             while (!st.isEmpty() && st.peek() <= arr[i])
//                 st.pop();
//             if(st.isEmpty())
//             System.out.print("-1"+" ");
//             else
//             System.out.print(st.peek()+" ");
//             st.push(arr[i]);
//         }
        
//     }
//     public static void main(String[] args) {
//         int[] arr = {10,4, 5, 20,40,12, 30};
//         int n = arr.length;
//         prevGreater(arr,n);
//     }
// }



public class PreviousGreaterElement {
    public static void prevGreater(int[] arr,int n) {
        Stack<Integer> st = new Stack<>();
        // st.push(arr[0]);
        // System.out.print("1"+" ");
        for (int i = 0; i< n; i++) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i])
                st.pop();
            if(st.isEmpty())
            System.out.print(i+1+" ");
            else
            System.out.print(i-st.peek()+" ");
            st.push(i);
        }
        
    }
    public static void main(String[] args) {
        // int[] arr = {10,4, 5, 20,40,12, 30};
        int[] arr = {100,80,60, 70,60,75,85};
        int n = arr.length;
        prevGreater(arr,n);
    }
}
