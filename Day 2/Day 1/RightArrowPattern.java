
import java.util.Scanner;

public class RightArrowPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System .out.println("Enter any number:");
        int n = sc.nextInt();

        
        for (int i = n; i >= 1; i--) {
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        
        for (int i = 2; i <= n; i++) {
            for (int j = n - i; j > 0; j--) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
        sc.close();
    }
}