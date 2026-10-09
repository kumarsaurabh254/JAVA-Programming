import java.util.Scanner;

public class tribonaccinumber {
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
            System.out.println("Enter the number:");
            int n =Sc.nextInt();

            int term0 = 0 ;
            int term1 = 1 ;
            int term2 = 1 ;
            
            for (int i = 3 ; i <= n ; i++)
            {

                int term = term0 +term1 +term2 ;

                term0=term1;
                term1=term2;
                term2=term;
                System.out.print(term0 +" ");
            }

           
                
               
            }

        }
    }
    

