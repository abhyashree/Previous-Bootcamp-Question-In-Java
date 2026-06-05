import java.util.Scanner;

public class IntegerAB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");

        long n = sc.nextLong();

        long a = 1;
        long b = 1;

        for (long i = 2; i * i <= n; i++) {
            int count = 0;

            while (n % i == 0) {
                count++;
                n /= i;
            }

            a *= (long) Math.pow(i, count / 3);
            b *= (long) Math.pow(i, count % 3);
        }

        if (n > 1) {
            b *= n;
        }

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        sc.close();
    }
}