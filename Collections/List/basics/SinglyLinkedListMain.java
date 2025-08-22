import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SinglyLinkedListMain {
    @SuppressWarnings("unused")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null;

        // Insert at the beginning
        Node newNode1 = new Node(10);
        newNode1.next = head;
        head = newNode1;

        // Insert at the end
        Node newNode2 = new Node(20);
        if (head == null) {
            head = newNode2;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode2;
        }

        // Insert at a specific position (2nd position)
        Node newNode3 = new Node(15);
        int position = 2;
        if (position == 0) {
            newNode3.next = head;
            head = newNode3;
        } else {
            Node temp = head;
            for (int i = 0; temp != null && i < position - 1; i++) {
                temp = temp.next;
            }
            if (temp != null) {
                newNode3.next = temp.next;
                temp.next = newNode3;
            } else {
                System.out.println("Position out of bounds");
            }
        }

        // Display the linked list
        System.out.print("Linked List: ");
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");

        // Delete a node by value (delete 10)
        int key = 10;
        if (head != null && head.data == key) {
            head = head.next;
        } else {
            Node prev = null;
            temp = head;
            while (temp != null && temp.data != key) {
                prev = temp;
                temp = temp.next;
            }
            if (temp != null) {
                prev.next = temp.next;
            }
        }

        // Display the linked list after deletion
        System.out.print("After Deletion: ");
        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");

        // Search for an element (search for 15)
        int searchKey = 15;
        temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.data == searchKey) {
                found = true;
                break;
            }
            temp = temp.next;
        }
        System.out.println("Is " + searchKey + " present? " + found);

        sc.close();
    }
}
