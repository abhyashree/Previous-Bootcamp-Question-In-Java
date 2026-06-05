import java.util.Scanner;

public class TriangleValidAngleSide{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 3 angles:");
        int angle1 = sc.nextInt();
        int angle2 = sc.nextInt();
        int angle3 = sc.nextInt();

        if (angle1 + angle2 + angle3 == 180 &&
            angle1 > 0 && angle2 > 0 && angle3 > 0) {
            System.out.println("Valid Triangle by Angles");
        } else {
            System.out.println("Invalid Triangle by Angles");
        }

        System.out.println("Enter 3 sides:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a + b > c &&
            b + c > a &&
            a + c > b) {
            System.out.println("Valid Triangle by Sides");
        } else {
            System.out.println("Invalid Triangle by Sides");
        }

        sc.close();
    }
}