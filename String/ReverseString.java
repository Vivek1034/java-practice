public class ReverseString {
    public static void main(String[] args) {
        String s = "Hello World";
        String t="";
        for(int i=s.length()-1;i>=0;i++){
            t+=s.charAt(i);
        }
        System.out.println(t);
    }
}
