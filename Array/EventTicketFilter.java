import java.util.Scanner;

public class EventTicketFilter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String tn=sc.nextLine();
        
        for (int i = 0; i < tn.length(); i++) {
            char ch=tn.charAt(i);
            if(ch=='E' && tn.charAt(i+1)=='F') {
                continue;    
            } else if(ch=='5' && tn.charAt(i+1)=='6') {
                continue;
            } else if(ch=='G') {
                continue;
            } else {
                System.out.print(ch);
            }           
        }
    }
}

















// import java.util.*;

// public class EventTicketFilter {
//     public static String filterTicket(String ticket) {
//         return ticket.replaceAll("EF|56|G", "");
//     }

//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
        
//         System.out.println("Enter number of tickets:");
//         int n = scanner.nextInt();
//         scanner.nextLine(); // Consume newline
        
//         String[] tickets = new String[n];
        
//         System.out.println("Enter ticket numbers:");
//         for (int i = 0; i < n; i++) {
//             tickets[i] = scanner.nextLine();
//         }
        
//         System.out.println("Filtered ticket numbers:");
//         for (String ticket : tickets) {
//             System.out.println(filterTicket(ticket));
//         }
        
//         scanner.close();
//     }
// }
