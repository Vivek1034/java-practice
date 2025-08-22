// leetcode->92

class Node {
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
        } else {
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public Node reverse(Node head){
        Node curr = head;
        Node prev = null;
        Node Next = null;
        while(curr != null){
            Next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = Next;
        }
        return prev; // important fix: return new head
    }

    public Node reverseBetween(Node head, int left, int right){
        if (head == null || left == right) return head;

        Node a = null, b = null, c = null, d = null;
        Node temp = head;
        int pos = 1;

        while (temp != null) {
            if (pos == left - 1) a = temp;
            if (pos == left) b = temp;
            if (pos == right) c = temp;
            if (pos == right + 1) d = temp;
            temp = temp.next;
            pos++;
        }

        if (c != null) c.next = null; // detach
        Node newHead = reverse(b);    // reverse b to c

        if (a != null) {
            a.next = newHead;
        } else {
            head = newHead; // if reversing from start
        }

        // b becomes tail after reverse, attach d
        if (b != null) b.next = d;

        this.head = head; // update list's head
        return head;
    }

    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
        System.out.println();
    }
}

public class RevereLinkedListII {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println("Before reversing:");
        list.display();

        list.reverseBetween(list.head, 2, 4);

        System.out.println("After reversing:");
        list.display();
    }
}
