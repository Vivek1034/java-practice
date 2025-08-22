// leetcode->86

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
    public Node partitionlist(Node head,int x){
        Node a=new Node(-1);
        Node b=new Node(-1);
        Node tempA=a;
        Node tempB=b;
        Node temp=head;
        while(temp!=null){
            if(temp.data<x){
                tempA.next=temp;
                tempA=tempA.next;
            }
            else{
                tempB.next=temp;
                tempB=tempB.next;
            }
            temp=temp.next;
        }
        tempB.next=null;
        a=a.next;
        b=b.next;
        if(a==null) return b;
        tempA.next=b;
        return a;
    }    
    public void display(){
        Node temp=head;
        while (temp!=null) {
            System.out.println(temp.data);
            temp=temp.next;
        }
        System.out.println();
    }
}

public class PartitionList {
    public static void main(String[] args) {
        LinkedList list=new LinkedList();
        list.add(1);
        list.add(4);
        list.add(3);
        list.add(2);
        list.add(5);
        list.add(2);
        System.out.println("List before partition:");
        list.display();

        list.partitionlist(list.head,3);
        
        System.out.println("List after partition:");
        list.display();
    }
}
