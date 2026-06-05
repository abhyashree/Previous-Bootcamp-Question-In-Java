
import java.util.Scanner;
public class ArmstrongNumber {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number:");
        int num = sc.nextInt();
        int Original  = num;
        int sum = 0;
        while( num > 0)
        {
        
        
           int  rem = ( num % 10);
            sum = sum + rem * rem * rem ;
            num = num / 10;

        }
        if ( sum == Original)
        {
            System.out.println("Armstrong Number:");

        }
        else{
            System.out.println("Not a Armstrong number:");
        }
    
        sc.close();
    } 
    
}
