
import java.util.Scanner;
public class SumNaturalNumber {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int sum = n*(n+1)/2;
System.out.println("Sum of Natural Number = "+ sum);
sc.close();
        
    

        }
    }
    

