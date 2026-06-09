
import java.util.Scanner;

public class NumberCount {

    static int countDigits(int n) {
        if (n < 10) {
            return 1;
        }
        return 1 + countDigits(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Number of digits = " + countDigits(Math.abs(num)));

        sc.close();
    }
}
