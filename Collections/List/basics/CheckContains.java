class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        // this.next = null;
    }
}

class LinkedList {
    Node head;

    public void insert(int data) {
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

    // public boolean contains(int value) {
    //     Node temp = head;
    //     while (temp != null) {  
    //         if (temp.data == value) { 
    //             return true;
    //         }
    //         temp = temp.next;
    //     }
    //     return false; 
    // }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}

public class CheckContains {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insert(20);
        list.insert(30);
        list.insert(40);
        list.display();

        
        // System.out.println("Contains 30? " + list.contains(30));  
        // System.out.println("Contains 50? " + list.contains(50));  
    }
}
