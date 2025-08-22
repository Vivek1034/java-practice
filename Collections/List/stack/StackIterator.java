import java.util.Iterator;
import java.util.Stack;

public class StackIterator {
    public static void main(String[] args) {
        Stack<String> stack=new Stack<String>();
        stack.push("geeks");
        stack.push("nvfo");
        stack.push("ldjbfj");

        Iterator<String> itr=stack.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next()+" ");
        }
    }
}
