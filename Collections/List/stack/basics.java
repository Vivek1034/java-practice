import java.util.Stack;

public class basics {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(23);
        st.push(34);
        st.push(879);
        System.out.println(st);
        // System.out.println(st.peek());
        // System.out.println(st.pop());
        // System.out.println(st.pop());
        // System.out.println(st.size());
        // System.out.println(st);

        while(st.size()>1){
            st.pop();
        }
        System.out.println(st.peek());
    }
}
