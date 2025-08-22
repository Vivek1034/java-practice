
class Node{
    int data;
    Node next; 
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class ListNodeClass {
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public static void displayRecursive(Node head){
        if(head==null){
            return;
        } 
        System.out.println(head.data); 
        displayRecursive(head.next);
        
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        displayRecursive(a);
        
        // Node temp=a;

        // while(temp!=null){
        //     System.out.println(temp.data);
        //     temp=temp.next;
        // }

        // System.out.println(a.data);
        // System.out.println(b);
        // System.out.println(b.data);
        // System.out.println(a.next.next.data);
    }
}
