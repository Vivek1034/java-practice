import java.util.Stack;

public class reverse {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(566);
        st.push(67);
        st.push(879);
        st.push(5);
        st.push(89);
        System.out.println(st);
        Stack<Integer> a=new Stack<>();
        while(!st.isEmpty()){
            a.push(st.pop());
        }
        System.out.println(a);
    }
}
