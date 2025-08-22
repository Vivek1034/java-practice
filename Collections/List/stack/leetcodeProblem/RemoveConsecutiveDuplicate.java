
import java.util.Scanner;
import java.util.Stack;
class Solution{
    public String removeDuplicates(String s){
        Stack<Character> st=new Stack<>();
        for(char c:s.toCharArray()){
            if(!st.isEmpty() && st.peek()==c) st.pop();
            else st.push(c);
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty())
        sb.append(st.pop());
        return sb.reverse().toString();
    }
}
public class RemoveConsecutiveDuplicate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Solution sol=new Solution();
        // String a="abbaca";
        String a=sc.next();
        System.out.println(sol.removeDuplicates(a));
    }
}
