// import java.util.LinkedHashMap;
// import java.util.Map;
// import java.util.Scanner;

// public class FirstNonRepeatingchar {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();

        
//         LinkedHashMap<Character, Integer> charCountMap = new LinkedHashMap<>();

//         for (char ch : str.toCharArray()) {
//             charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
//         }
        
//         // Find the first non-repeating character
//         for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
//             if (entry.getValue() == 1) {
//                 System.out.println("First non-repeating character: " + entry.getKey());
//                 return;
//             }
//         }
        
//         System.out.println("No non-repeating character found.");
//     }
// }





// import java.util.Arrays;
// import java.util.Scanner;
// public class FirstNonRepeatingchar {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         String str=sc.nextLine();
//         char[] ch=str.toCharArray();
//         Arrays.sort(ch);
//         for(char i=0;i<ch.length;i++) {
//             if(ch[i]!=ch[i+1]) {
//                 System.out.println(ch[i]);
//                 break;                
//             }           
//         }
//     }
// }



import java.util.Scanner;

public class FirstNonRepeatingchar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int[] ch= new int[256]; 
        for (char i : str.toCharArray()) {
            ch[i]++;
        }

        for (char i : str.toCharArray()) {
            if (ch[i] == 1) {
                System.out.println("First non-repeating character: " + i);
                return;
            }
        }

        System.out.println("No non-repeating character found.");
    }
}
