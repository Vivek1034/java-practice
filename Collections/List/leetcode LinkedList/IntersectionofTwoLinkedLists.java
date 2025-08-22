
// leetcode->160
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
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public Node intersection(Node headA, Node headB) {
        int lenA = 0, lenB = 0;
        Node tempA = headA, tempB = headB;

        while (tempA != null) {
            lenA++;
            tempA = tempA.next;
        }
        while (tempB != null) {
            lenB++;
            tempB = tempB.next;
        }

        tempA = headA;
        tempB = headB;

        if (lenA > lenB) {
            for (int i = 0; i < lenA - lenB; i++) {
                tempA = tempA.next;
            }
        } else {
            for (int i = 0; i < lenB - lenA; i++) {
                tempB = tempB.next;
            }
        }

        while (tempA != null && tempB != null) {
            if (tempA == tempB) {
                return tempA;
            }
            tempA = tempA.next;
            tempB = tempB.next;
        }

        return null;
    }
}

public class IntersectionofTwoLinkedLists {
    public static void main(String[] args) {
        // Creating common intersection node
        Node common = new Node(8);
        common.next = new Node(4);
        common.next.next = new Node(5);

        // First list: 4 -> 1 -> 8 -> 4 -> 5
        LinkedList list1 = new LinkedList();
        list1.head = new Node(4);
        list1.head.next = new Node(1);
        list1.head.next.next = common;

        // Second list: 5 -> 6 -> 1 -> 8 -> 4 -> 5
        LinkedList list2 = new LinkedList();
        list2.head = new Node(5);
        list2.head.next = new Node(6);
        list2.head.next.next = new Node(1);
        list2.head.next.next.next = common;

        System.out.print("List 1: ");
        list1.display();

        System.out.print("List 2: ");
        list2.display();

        Node intersection = list2.intersection(list1.head, list2.head);
        if (intersection != null) {
            System.out.println("Intersection at node with value: " + intersection.data);
        } else {
            System.out.println("No intersection found.");
        }
    }
}
