// leetcode->148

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
        if(head==null) {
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
    public Node merge(Node list1,Node list2){
        Node dummy=new Node(100);
        Node temp=dummy;
        Node temp1=list1;
        Node temp2=list2;
        while(temp1!=null && temp2!=null){
            if(temp1.data<temp2.data){
                temp.next=temp1;
                temp1=temp1.next;
            }
            else{
                temp.next=temp2;
                temp2=temp2.next;
            }
            temp=temp.next;
        }
        if(temp1==null) temp.next=temp2;
        else temp.next=temp1;
        return dummy.next;
    }
    public Node sortList(Node head){
        if(head==null || head.next==null) return head;
        Node firstHalf=head;
        Node slow=head;
        Node fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node secondHalf=slow.next;
        slow.next=null;
        firstHalf=sortList(firstHalf);
        secondHalf=sortList(secondHalf);
        Node ans=merge(firstHalf,secondHalf);
        return ans;
    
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

public class SortList {
    public static void main(String[] args) {
        LinkedList list=new LinkedList();
        list.add(4);
        list.add(2);
        list.add(1);
        list.add(3);
        System.out.println("list before sorting:");
        list.display();
        list.head=list.sortList(list.head);
        System.out.println("list after sorting:");
        list.display();
    }
}
