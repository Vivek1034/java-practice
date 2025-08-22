// public class SortArray {
//     public static void selectionSort(int[] arr) {
//         int n=arr.length;
//         for(int i=0;i<n-1;i++){
//             int minIdx=i;
//             for(int j=i+1;j<n;j++){
//                 if(arr[j]<arr[minIdx]){
//                     minIdx=j;
//                 }
//             }
//             int temp=arr[i];
//             arr[i]=arr[minIdx];
//             arr[minIdx]=temp;
//         }
//     }
//     public static void main(String[] args) {
//         int[] arr={3,98,24,967,735};
//         System.out.println("original");
//         printArray(arr);
//         selectionSort(arr);
//         System.out.println("SOrted array");
//         printArray(arr);
//     }
//     public static void printArray(int[] arr){
//         for(int num:arr){
//             System.out.println(num+" ");
//         }
//         System.out.println();
//     }
// }

// Ascending sorting
// public class SortArray{
//     public static void main(String[] args) {
//         int[] arr={3,98,24,967,735};
//         for(int i=0;i<arr.length;i++){
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[i]>arr[j]){
//                     int temp=arr[i];
//                     arr[i]=arr[j];
//                     arr[j]=temp;

//                 }
//             }
            
//         }
//         for(int i:arr){
//             System.out.println(i);
//         }
        
//     }
// }



// descending sorting
public class SortArray{
    public static void main(String[] args) {
        int[] arr={3,98,24,967,735};
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]<arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;

                }
            }
            
        }
        for(int i:arr){
            System.out.println(i);
        }
        
    }
}