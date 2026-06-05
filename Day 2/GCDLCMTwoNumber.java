import java.util.Scanner;

public class GCDLCMTwoNumber {
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number:");
        int a = sc.nextInt();
        System.out.println("enter second number:");
        int b = sc.nextInt();
        int x = a;
        int y = b;
        while(y != 0)
        {
            int temp = y;
            y = x % y;
            x = temp;

        }
        int gcd = x;
        int lcm = (a*b) / gcd;
        System.out.println("GCD = " + gcd);
        System.out.println("LCM = " + lcm);
        sc.close();
    }
    }

