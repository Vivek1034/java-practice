public class UppercasetoLast {
    public static void main(String[] args) {
        String s = "HelloWorld";
        StringBuilder ans = new StringBuilder();
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i)>='A' && s.charAt(i)<='Z'){
                ans.append(s.charAt(i));
            }else{
                b.append((char)(s.charAt(i)));
            }
        }
        System.out.println(b.toString()+ans.toString());
    }
}
