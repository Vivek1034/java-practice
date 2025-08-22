public class FractionClass {
    public static Fraction add(Fraction f1, Fraction f2) {
        int numerator = f1.numerator * f2.denominator + f2.numerator * f1.denominator;
        int denominator = f1.denominator * f2.denominator;
        Fraction result = new Fraction(numerator, denominator);
        result.simplify();
        return result;
    }
    public static int gcd(int numerator, int denominator) {
        int min = Math.min(numerator, denominator);
        for (int i = min; i >= 1; i--) {
            if (numerator % i == 0 && denominator % i == 0) {
                return i;
            }
        }
        return 1;
    }

    public static class Fraction {
        int numerator;
        int denominator;

        Fraction(int numerator, int denominator) {
            this.numerator = numerator;
            this.denominator = denominator;
        }

        public void simplify() {
            int hcf = gcd(numerator, denominator);
            numerator = numerator / hcf;
            denominator = denominator / hcf;
        }

       
    }

    public static void main(String[] args) {
        Fraction f1 = new Fraction(7, 21);
        Fraction f2 = new Fraction(3, 7);
        System.out.println("Fraction: " + f1.numerator + "/" + f1.denominator);
        System.out.println("Fraction: " + f2.numerator + "/" + f2.denominator);
        
        Fraction result=add(f1,f2);
        System.out.println("Fraction: " + result.numerator + "/" + result.denominator);
    }
}
