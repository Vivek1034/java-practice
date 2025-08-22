import java.util.Scanner;
public class FindVowelandConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = new String("Hello World");
        int cons=1;
        int vow=1;  
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){ 
                vow++;
            }   
            else{
                cons++;
            }
        }
        System.out.println(vow);
        System.out.println(cons);
    }
}
