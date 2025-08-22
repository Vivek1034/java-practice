import java.util.*;
public class DequeExample {
    public static void main(String[] args) {
        Deque<Integer> q=new LinkedList<>();
        q.addLast(5);
        q.addLast(6);
        q.addLast(7);
        q.addLast(8);
    
        System.out.println(q);
        q.addFirst(4);
        System.out.println(q);
        q.removeLast();
        System.out.println(q);
        q.removeFirst();
        System.out.println(q);
        System.out.println(q.getFirst());
        System.out.println(q.getLast());
        q.remove();
        System.out.println(q);
        q.removeAll(q);
        q.removeFirstOccurrence(q);
        q.removeLastOccurrence(q);
        System.out.println(q);
    }
}
