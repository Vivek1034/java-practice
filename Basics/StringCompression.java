 import java.util.Scanner;

// public class StringCompression {
//     public static String compressString(String str) {
//         StringBuilder compressed = new StringBuilder();
//         int count = 1;

//         for (int i = 0; i < str.length(); i++) {
//             if (i < str.length()-1  && str.charAt(i) == str.charAt(i + 1)) {
//                 count++;
//             } else {
//                 compressed.append(str.charAt(i)).append(count);
//                 count = 1;
//             }
//         }
        
//         return compressed.toString();
//     }

//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
//         System.out.print("Enter a string: ");
//         String input = scanner.next();
        
//         String compressed = compressString(input);
//         System.out.println("Compressed String: " + compressed);
//     }
// }
public class StringCompression{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        int count=1;
        for(int i=0;i<s.length();i++){
            if(i<s.length()-1 && s.charAt(i)==s.charAt(i+1)){
                count++;
            }
            else{
                System.out.print(s.charAt(i)+""+count);
                count=1; 
            }
        }
    }
}