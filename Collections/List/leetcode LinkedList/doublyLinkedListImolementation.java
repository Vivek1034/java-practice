class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
    }
}
public class doublyLinkedListImolementation {
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void displayReverse(Node tail){
        Node temp=tail;
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.prev;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a=new Node(10);
        Node b=new Node(20);
        Node c=new Node(30);
        Node d=new Node(40);
        a.next=b;  b.prev=a;
        b.next=c;  c.prev=b;
        c.next=d;  d.prev=c;
        display(a);
        displayReverse(d);
    }   
}
