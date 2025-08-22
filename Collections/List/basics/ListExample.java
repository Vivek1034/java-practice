import java.util.*;

public class ListExample {
    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();
        list.add("Vivek");
        list.add("Jude");
        list.add("Birju");
        list.set(1,"vijay");
        // Collections.sort(list);
        Iterator<String> itr=list.iterator();
        while(itr.hasNext()){
        
            System.out.println(itr.next());
        }
        
    }
}
