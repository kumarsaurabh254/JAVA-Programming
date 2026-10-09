
import java.util.Scanner;
public class sumtonbyforloop {

    public static void main(String[] args) {
        
        try(Scanner Sc = new Scanner(System.in))
        {

        System.out.println("Enter the number:");
        int n = Sc.nextInt();

        int i ,  sum = 0 ;

        for(i = 1; i<=n ; i++)
        {
            sum = sum + i ;

        }
        System.out.println("The sum of first n natural number is:"+sum);
    }
}
    
}
