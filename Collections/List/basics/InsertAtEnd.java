//Node class
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// LinkedList class
class LinkedList {
    Node head;

    //Method to insert at the end
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        
        //If the list is empty, make the new node the head
        if (head == null) {
            head = newNode;
            return;
        }

        //Traverse to the last node
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        //Insert the new node at the end
        temp.next = newNode;
    }

    //Method to display the linked list
    public void display() {
        Node temp = head;
        while (temp.next != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}
    //Main method
public class InsertAtEnd {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);

        list.display(); // Output: 10 -> 20 -> 30 -> 40 -> NULL
    }
}



// // Node class
// class Node {
//     int data;
//     Node next;

//     public Node(int data) {
//         this.data = data;
//         this.next = null;
//     }
// }

// // LinkedList class
// class LinkedList {
//     Node head;
//     Node tail;
//     int size;
    

//     // Method to insert at the end
//     public void insertAtEnd(int val) {
//         Node temp = new Node(val);
//         if (head == null) {
//             head = tail = temp;
//         } else {
//             tail.next = temp;
//             tail = temp;
//         }
//         size++;
//     }
//     int get(int index) {
    
//         if(index==size-1){
//             return tail.data;
//         }
//         if (index < 0 || index >= size) {
//             System.out.println("Invalid index");
//             return -1;
//         }
//         Node temp = head;
//         for (int i = 0; i < index; i++) {
//             temp = temp.next;
//         }
//         return temp.data;   
//     }
//     // void deleteAtHead() throws Error {
//     //     if (head == null) {
//     //         throw new Error("List is empty");
//     //     }
//     //     head = head.next;
//     //     size--;
//     // }
//     void deleteAtIndex(int index) throws Error {
//         if (head == null) {
//             throw new Error("List is empty");
//         }
//         if (index < 0 || index >= size) {
//             System.out.println("Invalid index");
            
//         }
//         Node temp = head;
//         for (int i = 1; i <= index-1; i++) {
//             temp = temp.next;
//         }
//         if(temp.next==tail){
//             tail=temp;
//         }
//         temp.next= temp.next.next;
//         size--;
//     }
//     public void display() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }
//         System.out.println("NULL");
//     }
// }

// // Main class
// public class InsertAtEnd {
//     public static void main(String[] args) {
//         LinkedList list = new LinkedList();
//         list.insertAtEnd(10);
        
//         list.insertAtEnd(20);
//         list.insertAtEnd(30);
//         list.insertAtEnd(40);
//         // list.deleteAtHead();
//         list.display(); 
//         list.deleteAtIndex(1);
//         list.display(); 
//         System.out.println(list.size);
//         System.out.println("Element at index 2 is " + list.get(2));
//     }
// }