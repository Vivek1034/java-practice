import java.util.Stack;

public class ReverseStackRecursively {
    public static void displayreverse(Stack<Integer> st){
        if(st.isEmpty()) return;
        int top=st.pop();
        System.out.println(top);
        displayreverse(st);
        st.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st);
        displayreverse(st);
    }
}
