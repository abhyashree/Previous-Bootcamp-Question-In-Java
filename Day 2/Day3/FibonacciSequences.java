import java.util.Scanner;

public class FibonacciSequences {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of terms:");
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        int sum = 0;
        System.out.println("Fibonacci Sequences:");
        for(int i = 0; i < n; i++)
        {
            System.out.print(a + " ");
            sum = a + b;
            a = b;
            b = sum;

        }
        sc.close();
    }
    
}
