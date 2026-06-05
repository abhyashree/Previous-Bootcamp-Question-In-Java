
import java.util.Scanner;

public class UnitConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in km: ");
        double km = sc.nextDouble();

        double meter = km * 1000;

        System.out.println("Meters = " + meter);

        sc.close();
    }
}
