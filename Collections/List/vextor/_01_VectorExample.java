package Collections.List.vextor;
import java.util.*;
import java.io.*;


public class _01_VectorExample {
    public static void main(String[] args) {
        int[] arr=new int[]{1,2,3,4};
        Vector<Integer> v=new Vector<>();
        Hashtable<Integer,String> h=new Hashtable<>();
        v.add(1);
        v.add(2);
        v.add(3);
        System.out.print(v+" ");
        System.out.println();
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        h.put(1, "vivo");
        h.put(2, "hello");
        h.put(3, "hbdisd");
        System.out.println(h+" ");
    }
}
