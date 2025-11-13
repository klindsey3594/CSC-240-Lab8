import java.util.Scanner;

public class RationalTest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try {
            System.out.print("Enter positive integer as numerator: ");
            int num = scan.nextInt();

            System.out.print("Enter positive integer as denominator: ");
            int den = scan.nextInt();

            RationalNumber r = new RationalNumber(num, den);

            int gcd = r.gcd(r.getNumerator(), r.getDenominator());

            System.out.println("Greatest common denominator of " 
                               + num + "/" + den + " is " + gcd);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        }

        scan.close();
    }
}
