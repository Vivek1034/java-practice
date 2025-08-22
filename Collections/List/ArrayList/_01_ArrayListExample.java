import java.util.*;

public class _01_ArrayListExample {
    public static void main(String[] args) {
        ArrayList<Integer> a=new ArrayList<>();
        for(int i=1;i<=5;i++){
            a.add(i);
        }
        System.out.println(a);
        a.remove(3);
        System.out.println(a);
        for(int i=0;i<a.size();i++){
            System.out.print(a.get(i)+" ");
        }
    }
}
