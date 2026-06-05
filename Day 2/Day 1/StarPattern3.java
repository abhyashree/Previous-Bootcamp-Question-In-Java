
import java.util.Scanner;
public class StarPattern3 {
    public static void main (String args[]){
    Scanner sc = new Scanner (System.in);
    System.out.println(" enter a number:");
    int n = sc.nextInt();
    for(int part = 0; part < 3;part++){

    for(int i = 1; i <= n; i++)
    {
          for(int s = 0; s < part*2;s++)
            {
                System.out.print(" ");
            }
            
           
        for(int j=1;j<=i;j++)
        {
            System.out.print("*");
        }
    System.out.println();

    }
    System.out.println();
}
sc.close();
}
}