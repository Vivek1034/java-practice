import java.util.Arrays;

public class NumberofPossibleTriangle {
    public static void main(String[] args) {
        int[] arr = {7,1,4, 6, 3, 7,8};
        Arrays.sort(arr);
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    if (arr[i] + arr[j] > arr[k] && arr[j] + arr[k] > arr[i] && arr[k] + arr[i] > arr[j]) {
                        count++;
                    }
                }
            }
        }
        System.out.println("Number of possible triangles: " + count);
    }
}


// import java.util.Arrays;

// public class NumberofPossibleTriangle {
//     public static void main(String[] args) {
//         int[] arr = {7, 1, 4, 6, 3, 7, 8};
//         Arrays.sort(arr);
//         int count = 0;
//         int n = arr.length;

//         for (int i = n - 1; i >= 2; i--) {
//             int left = 0, right = i - 1;
//             while (left < right) {
//                 if (arr[left] + arr[right] > arr[i]) {
//                     count += (right - left);
//                     right--;
//                 } else {
//                     left++;
//                 }
//             }
//         }
        
//         System.out.println("Number of possible triangles: " + count);
//     }
// }
