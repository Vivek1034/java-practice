import java.util.*;

class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data=data;
    }
}

public class Traversals {
    static int n;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Node a=new Node(1);
        Node b=new Node(2);
        Node c=new Node(3);
        Node d=new Node(4);
        Node e=new Node(5);
        Node f=new Node(6);
        Node g=new Node(7);
        a.left=b;a.right=c;
        b.left=d;b.right=e;
        c.left=f;c.right=g;
        System.out.println("Preorder:");
        preorder(a);

        System.out.println();
        System.out.println("In order:");
        inorder(a);

        System.out.println();
        System.out.println("Postorder:");
        postorder(a);

        System.out.println();
        System.out.println("levelOrder:");
        // levelOrder(a);
        for(int x=0;x<=2;x++){
            n=x;
            NthLevel(a, 0);
            System.out.println();
        }

        // System.out.println();
        // System.out.println("Enter n:");
        // n=sc.nextInt();
        // NthLevel(a,0);

    }
    private static void NthLevel(Node root,int level){
        if(root==null) return;
        if(level==n) System.out.print(root.data+" ");
        NthLevel(root.left, level+1);
        NthLevel(root.right, level+1);
    }
    // private static void levelOrder(Node root){
        
    //     Queue<Node> q=new LinkedList<>();
    //     if(root!=null) q.add(root);
    //     while(q.size()>0){
    //         Node front=q.remove();
    //         System.out.print(front.data+" ");
    //         if(front.left!=null) q.add(front.left);
    //         if(front.right!=null) q.add(front.right);
    //     }
    // }
    private static void preorder(Node root){
        if(root==null) return;
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    private static void inorder(Node root){
        if(root==null) return;
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    private static void postorder(Node root){
        if(root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
    }
}
