// Node class
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// LinkedList class
class LinkedList {
    Node head;
    public void insertAtPosition(int data, int position) {
        Node newNode = new Node(data);
        if (position == 1) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node temp = head;
        int count = 1;
        while (temp != null && count < position - 1) {
            temp = temp.next;
            count++;
        }
        if (temp == null) {
            System.out.println("Position out of bounds! Inserting at the end.");
            return;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}
public class InsertAtAnyPosition {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        
        list.insertAtPosition(10, 1); 
        list.insertAtPosition(20, 2); 
        list.insertAtPosition(30, 3); 
        list.insertAtPosition(15, 2); 
        list.insertAtPosition(40, 10); 

        list.display(); 
    }
}
