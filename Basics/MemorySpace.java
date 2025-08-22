import java.util.Scanner;
public class MemorySpace{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int p=sc.nextInt();
        // if((n%100!=0 &&   n%4==0) || (n%400==0))  {
        //     System.out.println("is leap year");
        // }
        // else{
        //     System.out.println("not leap year");
        // }
    
        // int m=sc.nextInt();
        // int p=sc.nextInt();
        // if(n<=0 || m<=0 || p<=0){
        //     System.out.println("triangle is not possible");
        // }
        // else if((n+m)>=p && (n+p)>=m && (m+p)>=n){
        //     System.out.println("triangle is possilble");
        // }
        
        // else {
        //     System.out.println("triangle is not possible");
        // }
        if(n==m && n==p && m==p){
            System.out.println("all number are equal");
        }
        else if(n>m && n>p){
            System.out.println(n+" is greater");
        }
        else if(m>n && m>p){
            System.out.println(m+" is Greater");
        }
        else{
            System.out.println(p+" is Greater");
        }
        // int avg=(n+m+p)/3;
        // System.out.println("Average: "+avg);

        // int per=2*(m+n);
        // int area=m*n;
        // System.out.println("Perimeter: "+per);
        // System.out.println("Area: "+area);
        // for(int i=1;i<=10;i++){
        //     System.out.println(i*n);
        // }


        // int m=sc.nextInt();
        // int a=n+m;
        // int b=n-m;
        // int c=n*m;
        // int d=n/m;
        // int e=n%m;
        // System.out.println("Addition: "+a);
        // System.out.println("Subtraction: "+b);
        // System.out.println("Multiplication: "+c);
        // System.out.println("Division: "+d);
        // System.out.println("Modulus: "+e);

        // System.out.println("Size of char in bytes: " + Character.BYTES);
        // System.out.println("Size of char in bits: " + Character.SIZE);
        // System.out.println("Size of int in bytes: " + Integer.BYTES);   
        // System.out.println("Size of int in bits: " + Integer.SIZE);
        // System.out.println("Size of float in bytes: " + Float.BYTES);   
        // System.out.println("Size of float in bits: " + Float.SIZE);
        // System.out.println("Size of double in bytes: " + Double.BYTES);
        // System.out.println("Size of double in bits: " + Double.SIZE);
        // System.out.println("Size of long in bytes: " + Long.BYTES);
        // System.out.println("Size of long in bits: " + Long.SIZE);
        // System.out.println("Size of short in bytes: " + Short.BYTES);
        // System.out.println("Size of short in bits: " + Short.SIZE);
        // System.out.println("Size of byte in bytes: " + Byte.BYTES);
        // System.out.println("Size of byte in bits: " + Byte.SIZE);
        
        
        // double ans=(3.0*'e')-(6*10000000.1);
        // boolean a=true && true;
        // boolean b=false && true;
        // boolean c=((false && false) || (true && true));
        // System.out.println((101+0)/3);
        // System.out.println(ans);
        // System.out.println(a);
        // System.out.println(b);
        // System.out.println(c);
    }
}
