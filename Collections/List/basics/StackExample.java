import java.util.*;

public class StackExample {
    public static void main(String[] args) {
        Stack<String> stack=new Stack<>();
        stack.add("Vivek");
        stack.add("Jude");
        stack.add("Birju");
        stack.set(1,"vijay");
        stack.pop();
        // Collections.sort(list);
        Iterator<String> itr=stack.iterator();
        while(itr.hasNext()){
        
            System.out.println(itr.next());
        }
        
    }
}
