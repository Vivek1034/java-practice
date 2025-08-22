import java.util.Stack;

class Solution{
    public boolean isValid(String s){
        Stack<Character> st=new Stack<Character>();
        for(char c:s.toCharArray()){
            if(c=='(') st.push(')');
            else if(c=='{') st.push('}');
            else if(c=='[') st.push(']');
            else if(st.isEmpty() || st.pop()!=c) return false;
        }
        return st.isEmpty();
    }

}
public class ValidParanthesis{
    public static void main(String[] args) {
        Solution sol=new Solution();
        String test1="({})";
        String test2="([])";
        String test3="({]}";
        System.out.println(sol.isValid(test1));
        System.out.println(sol.isValid(test2));
        System.out.println(sol.isValid(test3));
    }
}