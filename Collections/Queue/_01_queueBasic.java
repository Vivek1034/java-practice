import java.util.LinkedList;
import java.util.Queue;

public class _01_queueBasic {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        System.out.println(q.isEmpty());
        q.add(9);
        q.add(34);
        q.add(5);
        q.add(546);
        System.out.println(q);
        q.remove();
        System.out.println(q);
        q.poll();
        System.out.println(q);
        System.out.println(q.peek());
    }
}
