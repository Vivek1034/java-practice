
import java.util.*;

public class Studentmarks {
    public static void main(String[] args) {
        Map<String, Integer> sm= new HashMap<>();

        sm.put("Alice", 25);
        sm.put("Bob", 30);
        sm.put("Charlie", 22);

        System.out.println("marks of Bob: " + sm.get("Bob"));

        for (String key : sm.keySet()) {
            System.out.println(key + " -> " + sm.get(key));
        }
    }
}


// import java.util.*;

// public class Studentmarks {
//     public static void main(String[] args) {
//         Map<Integer, String> sm= new HashMap<>();

//         sm.put(25, "alice");
//         sm.put(30, "bob");
//         sm.put(22, "charli");

//         System.out.println("name of student with marks 30: " + sm.get(30));

//         for (Integer key : sm.keySet()) {
//             System.out.println(key + " -> " + sm.get(key));
//         }
//     }
// }
