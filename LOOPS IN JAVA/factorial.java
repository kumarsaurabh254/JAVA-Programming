import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
           System.out.println("Enter the number to find the factorial:");
           int n = Sc.nextInt();

           int fact = 1 ;
           int i;

           for( i=1 ; i<= n ; i++)
           {
            fact = fact *i ;

           }
           System.out.println("The factorial of a "+ n +":" +fact);
        }
    }
}
