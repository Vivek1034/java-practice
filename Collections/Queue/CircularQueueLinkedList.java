
public class CircularQueueLinkedList  {
    static class Node {
        int data;
        Node next;
        Node(int d) {
            data = d;
            next = null;
        }
    }

    static class CQueue {
        Node front = null;
        Node rear = null;
        int size = 0;

        public void add(int x) {
            Node newNode = new Node(x);
            if (front == null) {
                front = rear = newNode;
                rear.next = front;
            } else {
                rear.next = newNode;
                rear = newNode;
                rear.next = front;
            }
            size++;
        }

        public int remove() throws Exception {
            if (front == null) {
                throw new Exception("Queue is empty!");
            }
            int val = front.data;
            if (front == rear) { 
                front = rear = null;
            } else {
                front = front.next;
                rear.next = front; 
            }
            size--;
            return val;
        }

        public int peek() throws Exception {
            if (front == null) {
                throw new Exception("Queue is empty!");
            }
            return front.data;
        }

        public boolean isEmpty() {
            return front == null;
        }

        public void display() {
            if (front == null) {
                System.out.println("Queue is empty!");
                return;
            }
            Node temp = front;
            System.out.print("Queue: ");
            do {
                System.out.print(temp.data + " ");
                temp = temp.next;
            } while (temp != front);
            System.out.println();
        }
    }

    public static void main(String[] args) throws Exception {
        CQueue q = new CQueue();

        q.display();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.display();

        System.out.println("Removed: " + q.remove());
        q.display();

        q.add(50);
        q.display();

        System.out.println("Front element: " + q.peek());
    }
}
