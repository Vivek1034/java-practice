import java.util.*;

// import Collections.List.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> list=new LinkedList<>();
        list.add("Vivek");
        list.add("Jude");
        list.add("Birju");
        list.set(1,"vijay");
        list.remove(2);
        list.add(2,"Naveen");
        list.removeLast();
        list.removeFirst();
        // Collections.sort(list);
        Iterator<String> itr=list.iterator();
        while(itr.hasNext()){
        
            System.out.println(itr.next());
        }
        
    }
}
