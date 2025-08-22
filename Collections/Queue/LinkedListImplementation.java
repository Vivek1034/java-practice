class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
    }
}

public class LinkedListImplementation {
    public static class QueueLL{
        Node head=null;
        Node tail=null;
        int size=0;
        public void add(int x){
            Node temp=new Node(x);
            if(size==0){
                head=tail=temp;
            }else{
                 tail.next=temp;
                 tail=temp;
            }
            size++;
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            return head.data;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            int x=head.data;
            head=head.next;
            size--;
            return x;
        }
        public void display(){
            if(size==0){
                System.out.println("Queue is Empty!");
            }
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        public boolean isEmpty(){
            if(size==0) return true;
            return false;
        }
    }
    public static void main(String[] args) {
        QueueLL q=new QueueLL();
        q.display();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.display();
        
        q.peek();
        // q.display();
        q.remove();
        q.display();
    }
}
