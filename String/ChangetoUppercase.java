import java.util.Scanner;
public class ChangetoUppercase {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String ans="";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>=97 && s.charAt(i)<=122){
                char a=s.charAt(i);
                ans+=(char)(a-32);
                
            }
            else{
                ans+=s.charAt(i);
                
            }
            
        }
        System.out.println(ans);
    }

}
