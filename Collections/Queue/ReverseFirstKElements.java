import java.util.*;

public class ReverseFirstKElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();

        // check if input exists and is integer
        if (!sc.hasNextInt()) {
            System.out.println("Please enter a valid integer for k!");
            sc.close();
            return;
        }
        int k = sc.nextInt(); 

        q.add(1);
        q.add(3);
        q.add(5);
        q.add(2);
        q.add(1);
        q.add(4);
        q.add(8);

        System.out.println("Original Queue: " + q);

        if (k <= 0 || k > q.size()) {
            System.out.println("Invalid value of k!");
            sc.close();
            return;
        }

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < k; i++) {
            st.push(q.remove());
        }
        while (!st.isEmpty()) {
            q.add(st.pop());
        }
        int size = q.size();
        for (int i = 0; i < size - k; i++) {
            q.add(q.remove());
        }

        System.out.println("Queue after reversing first " + k + " elements: " + q);
        sc.close();
    }
}
