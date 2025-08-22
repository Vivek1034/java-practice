// leetcode 237

class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }
    public Node findNode(int value) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == value) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    public void deleteNode(Node node) {
        if (node == null || node.next == null) return;
        node.data = node.next.data;
        node.next = node.next.next;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class DeleteNodeinaLinkedList {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.add(4);
        list.add(5);
        list.add(1);
        list.add(9);
        Node nodeToDelete = list.findNode(1);  

        System.out.println("Original Linked List:");
        list.display();

        list.deleteNode(nodeToDelete);  

        System.out.println("Linked List after deletion:");
        list.display();
    }
}
