public class _01_FunctionCalls {
    public static void apple(){
        System.out.println("i am a apple");
        mango();
    }
    public static void mango(){
        System.out.println("i am a mango");
        orange();
    }
    public static void orange(){
        System.out.println("i am a orange");
    }
    public static void main(String[] args) {
        System.out.println("i am in main method");
        apple();
    }
} 
