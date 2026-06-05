import java.util.Scanner;

public class Pallindrome {
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number:");
        int num = sc.nextInt();
        int Original = num;
        int reverse = 0;
        while(num > 0)
        {
          int rem = num % 10;
          reverse = (reverse*10) + rem;
          num = num/10;

        }
if(Original == reverse)
{
    System.out.println("Pallindrome Number");
}
else{
    System.out.println("not a Pallindrome Number:");
}
        sc.close();


    }
    
}
