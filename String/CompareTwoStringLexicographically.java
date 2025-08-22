public class CompareTwoStringLexicographically {
    public static void main(String[] args) {
        String str1 = new String("Hello World");
        String str2 = new String("Hello World");
        boolean flag = true;
        if(str1.length() != str2.length()){
            System.out.println("Strings are not equal");
        }
        else{
            for(int i=0;i<str1.length();i++){
                if(str1.charAt(i) != str2.charAt(i)){
                    flag = false;
                    break;
                }
            }
            if(flag == true){
                System.out.println("Strings are equal");
            }
            else{
                System.out.println("Strings are not equal");
            }
        }
    }
}
