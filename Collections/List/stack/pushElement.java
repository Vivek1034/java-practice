import java.util.Stack;

// public class pushElement {
//     public static void main(String[] args) {
//         Stack<Integer> st=new Stack<>();
//         st.push(10);
//         st.push(20);
//         st.push(30);
//         st.push(40);
//         System.out.println(st);
//         Stack<Integer> a=new Stack<>();
//         int p=50;
//         while(st.size()>0){
//             a.push(st.pop());
//         }
//         a.push(p);
//         System.out.println(a);
//         Stack<Integer> b=new Stack<>();
//         while(a.size()>0){
//             b.push(a.pop());
//         }
//         System.out.println(b);
//     }
// }




public class pushElement {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st);
        int p=50;
        int pos=2;
        Stack<Integer> a=new Stack<>();
        while(st.size()>=pos){
            a.push(st.pop());
        }
        st.push(p);
        System.out.println(a);
        
        while(a.size()>0){
            st.push(a.pop());
        }
        System.out.println(st);
    }
}
