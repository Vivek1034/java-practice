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

    // Method to insert at the end
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Method to delete a node from a given position
    public void deleteAtPosition(int position) {
        // If list is empty
        if (head == null) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }

        // If deleting the head node
        if (position == 1) {
            head = head.next;
            return;
        }

        Node temp = head;
        Node prev = null;
        int count = 1;

        // Traverse to the position
        while (temp != null && count < position) {
            prev = temp;
            temp = temp.next;
            count++;
        }

        // If position is out of bounds
        if (temp == null) {
            System.out.println("Position out of bounds! No deletion performed.");
            return;
        }

        // Remove the node by changing the previous node's next pointer
        prev.next = temp.next;
    }

    // Method to display the linked list
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}
    // Main method
public class DeleteAtAnyPosition {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);

        System.out.println("Original List:");
        list.display(); // Output: 10 -> 20 -> 30 -> 40 -> NULL

        list.deleteAtPosition(2); // Delete node at position 2

        System.out.println("After Deleting at Position 2:");
        list.display(); // Output: 10 -> 30 -> 40 -> NULL

        list.deleteAtPosition(1); // Delete node at position 1 (head node)

        System.out.println("After Deleting at Position 1:");
        list.display(); // Output: 30 -> 40 -> NULL
    }
}
