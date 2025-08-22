
// import java.util.*;

// public class VMSTracking {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
        
//         int N = scanner.nextInt(); 
//         int M = scanner.nextInt(); 
//         int K = scanner.nextInt(); 
        
//         List<Integer> ignored = new ArrayList<>();
//         List<Integer> tracked = new ArrayList<>();
        
//         for (int i = 0; i < M; i++) {
//             ignored.add(scanner.nextInt());
//         }

//         for (int i = 0; i < K; i++) {
//             tracked.add(scanner.nextInt());
//         }
        
//         int bothIgnoredAndTracked = 0;
//         int neitherIgnoredNorTracked = 0;

//         for (int i = 1; i <= N; i++) {
//             boolean isIgnored = ignored.contains(i);
//             boolean isTracked = tracked.contains(i);
            
//             if (isIgnored && isTracked) {
//                 bothIgnoredAndTracked++;
//             } else if (!isIgnored && !isTracked) {
//                 neitherIgnoredNorTracked++;
//             }
//         }
        
//         System.out.println(bothIgnoredAndTracked + " " + neitherIgnoredNorTracked);
//         scanner.close();
//     }
// }


import java.util.*;

public class VMSTracking {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int N = scanner.nextInt(); 
        int M = scanner.nextInt(); 
        int K = scanner.nextInt(); 

        int[] ig=new int[M];
        int[] tr=new int[K];
        for(int i=0;i<M;i++){
            ig[i]=scanner.nextInt();
        }
        for(int i=0;i<K;i++){
            tr[i]=scanner.nextInt();
        }
        int count=0;
        for(int j=0;j<M;j++){
            for(int k=0;k<K;k++){
                if(ig[j]==tr[k]){
                    count++;
                }
            }
        }
        int r=(M-count)+(K-count)+count;
        int ut=N-r;
        System.out.println(count +" "+ut);
    }
}
