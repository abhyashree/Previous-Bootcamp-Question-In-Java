import java.util.Scanner;

public class NthTermFibonacciSeries {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter term number:");
        int n = sc.nextInt();

        int a = 0;
        int b = 1;

        if (n == 1) {
            System.out.println("Nth Term = " + a);
        } else if (n == 2) {
            System.out.println("Nth Term = " + b);
        } else {
            int sum = 0;

            for (int i = 3; i <= n; i++) {
                sum = a + b;
                a = b;
                b = sum;
            }

            System.out.println("Nth Term of Fibonacci Series = " + b);
        }

        sc.close();
    
    }
    
    }
