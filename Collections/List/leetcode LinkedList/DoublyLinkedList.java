class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
    }
}
class DLL{
    Node head;
    Node tail;
    int size;
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    void insertAtTail(int data){
        Node temp=new Node(data);
        if(size==0) head=tail=temp;
        else{
            tail.next=temp;
            temp.prev=tail;
            tail=temp;
        }
        size++;
    }
    void insertAtHead(int data){
        Node temp=new Node(data);
        if(size==0) head=tail=temp;
        else{
            temp.next=head;
            head.prev=temp;
            head=temp;
        }
        size++;
    }
    void insert(int idx,int data){
        if(idx==0){
            insertAtHead(data);
            return;
        }
        if(idx==size){
            insertAtTail(data);
            return;
        }
        if(idx>size || idx<0){
            System.out.println("invalid Index");
            return;
        }
        Node temp=new Node(data);
        Node x=head;
        for(int i=1;i<idx-1;i++){
            x.next=temp;
        }
        Node y=x.next;
        x.next=temp;
        temp.prev=x;
        y.prev=temp;
        temp.next=y;
        size++;
    }
    void deleteAtHead() throws Error{
        if(size==0) throw new Error("List is empty");
        head=head.next;
        head.prev=null;
        size--;
    }
    void deleteAtTail() throws Error{
        if(size==0) throw new Error("List is empty");
        tail=tail.prev;
        tail.next=null;
        size--;
    }
}
public class DoublyLinkedList {
    public static void main(String[] args) {
        DLL list =new DLL();
        list.display();
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        list.insertAtTail(40);
        list.display();
        list.insertAtTail(50);
        list.display();
        list.insertAtHead(60);
        list.display();
        System.out.println(list.size);
        list.insert(2, 80);
        list.display();
    }   
}