// leetcode->2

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
    public Node addtwonumbers(Node l1,Node l2 ){
        Node dummy=new Node(-1);
        Node temp=dummy;
        
        int carry=0;
        while(l1!=null || l2!=null){
            int val1=0;
            int val2=0;
            if(l1!=null) val1=l1.data;
            if(l2!=null) val2=l2.data;
            int num=val1+val2+carry;
            Node newNode=new Node(num%10);
            temp.next=newNode;
            temp=temp.next;
            if(num>9) carry=1;
            else carry=0;
            if(l1!=null) l1=l1.next;
            if(l2!=null) l2=l2.next;

        }
        if(carry==1){
            Node newNode=new Node(1);
            temp.next=newNode;
            temp=temp.next;
        }
        return dummy.next;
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


public class AddTwoNumber {
    public static void main(String[] args) {
        LinkedList l1=new LinkedList();
        l1.add(9);
        l1.add(9);
        l1.add(9);
        l1.add(9);
        l1.add(9);
        l1.add(9);
        l1.add(9);
        l1.display();
        LinkedList l2=new LinkedList();
        l2.add(9);
        l2.add(9);
        l2.add(9);
        l2.add(9);
        l2.display();
        LinkedList result=new LinkedList();
        Node resHead=result.addtwonumbers(l1.head, l2.head);
        Node temp = resHead;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
