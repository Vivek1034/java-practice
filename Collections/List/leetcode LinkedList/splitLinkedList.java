// leetcode->725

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

    public int lengthOfList(Node head){
        int n=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next;
            n++;
        }
        return n;
    }

    public Node[] splitListToParts(Node head, int k) {
        int n=lengthOfList(head);
        int size=n/k;
        int extra=n%k;
        Node[] arr=new Node[k];
        int idx=0;
        Node temp=head;
        int len=1;
        while(temp!=null){
            int s=size;
            if(extra>0) s++;
            if(len==1) arr[idx++]=temp;
            if(len==s){
                Node a=temp.next;
                temp.next=null;
                temp =a;
                len=1;
                extra--;
            }
            else{
                len++;
                temp=temp.next;
            }
        }
        return arr;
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

class splitLinkedList {
    public static void main(String[] args) {
        LinkedList l1 = new LinkedList();
        l1.add(1);
        l1.add(2);
        l1.add(3);

        Node[] parts = l1.splitListToParts(l1.head, 5);

        printParts(parts); // output: [[1],[2],[3],[],[]]
    }

    public static void printParts(Node[] parts) {
        System.out.print("[");
        for (int i = 0; i < parts.length; i++) {
            System.out.print("[");
            Node temp = parts[i];
            while (temp != null) {
                System.out.print(temp.data);
                if (temp.next != null) System.out.print(",");
                temp = temp.next;
            }
            System.out.print("]");
            if (i != parts.length - 1) System.out.print(",");
        }
        System.out.println("]");
    }
}
