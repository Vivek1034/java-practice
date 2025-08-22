public class TrimingString {
    public static void main(String[] args) {
        String s = "  Hello World  ";
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                ans.append(s.charAt(i));
            }
        }
        System.out.println(ans.toString());
    }
}
