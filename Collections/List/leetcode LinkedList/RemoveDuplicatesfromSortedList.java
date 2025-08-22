// leetcode->83

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class LinkedList{
    Node head;
    public void add(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
        }
        else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }
    public Node remove(Node head){
        if(head==null) return head;
        Node a=head;
        Node b=head;
        while(b!=null){
            if(b.data==a.data) return b=b.next;
            else{
                a.next=b;
                a=b;
            }  
        }
        a.next=b;
        return head;
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}


public class RemoveDuplicatesfromSortedList {
    public static void main(String[] args) {
        LinkedList list=new LinkedList();
        list.add(1);
        list.add(1);
        list.add(2);
        System.out.println("original data in linkedlist:");
        list.display();

        list.head=list.remove(list.head);
        System.out.println("data after removing duplicate:");
        list.display();
    }
}
