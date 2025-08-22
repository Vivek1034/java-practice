// leetcode->876
class Node {
    int data;
    Node next;
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class Solution {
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
    public Node middleNode(Node head) {
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        
        System.out.println("Middle node value: " + slow.data);
        
        return slow;
    }

    // public void middleNode(Node head) {
    //     Node temp = head;
    //     int len = 0;

    //     while (temp != null) {
    //         temp = temp.next;
    //         len++;
    //     }
    //     int mid = len/2 ;  
    //     temp = head;
    //     for (int i = 0; i < mid; i++) {
    //         temp = temp.next;
    //     }
    //     if (temp != null) {
    //         System.out.println("Middle node value: " + temp.data);
    //     }
    // }
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+" ");
            // if (temp.next != null) System.out.print(" => ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class MiddleoftheLinkedList {
    public static void main(String[] args) {
        Solution list = new Solution();
        int[] values = {1, 3, 4, 5, 6, 7};
        for (int val : values) {
            list.add(val);
        }
        System.out.print("Linked list: ");
        list.display();

        list.middleNode(list.head);
    }
}
