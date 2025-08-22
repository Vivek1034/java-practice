class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
public class ShallowCopyOfANode {
    public static void main(String[] args) {
        Node a=new Node(10);
        System.out.println(a.data);
        Node temp=a;
        temp.data=20;
        System.out.println(a.data);
        System.out.println(temp.data); 
    }
}
