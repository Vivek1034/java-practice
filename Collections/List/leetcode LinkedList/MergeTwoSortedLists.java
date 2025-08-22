// leetcode->21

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
    public Node mergelist(Node list1,Node list2){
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
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class MergeTwoSortedLists{
    public static void main(String[] args) {
        LinkedList list1=new LinkedList();
        list1.add(1);
        list1.add(2);
        list1.add(4);
        System.out.println("List1:");
        list1.display();

        LinkedList list2=new LinkedList();
        list2.add(1);
        list2.add(3);
        list2.add(4);
        System.out.println("List2:");
        list2.display();

        LinkedList mergedList = new LinkedList();
        mergedList.head = mergedList.mergelist(list1.head, list2.head);
        System.out.println("After merging:");
        mergedList.display();
    
    }
}
