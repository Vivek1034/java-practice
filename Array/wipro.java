public class wipro {
    public static void main(String[] args) {
        int a=1234;
        int b=1234;
        int c=1234;
        int rem1=(a/1000)%10;
        
        int rem2=(b/100)%10;
        int mx=-1;
        while(c!=0){
            int rem3=c%10;
            if(rem3>mx) mx=rem3;
            c=c/10;
        }
        System.out.println((rem1*rem2)-mx);
    }
}
