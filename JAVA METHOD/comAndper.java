import java.util.Scanner;
public class comAndper {

    // public static int pc(int a)
    // {
    //     return a;
    // }
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.print("Enter the value of n:");
            int n = Sc.nextInt();

            System.out.print("Enter the value of r:");
            int r = Sc.nextInt();

            int nfact = 1 ;

            for(int i =1; i <= n ; i++)
            {
                nfact= nfact*i;
            }

            int rfact =1 ;

            for(int i = 1 ; i <= r ; i++)
            {
                rfact*= i ;
            }
           
            int n_rfact=  1 ;

            for(int i = 1 ; i <=  n-r ; i++)
            {
                n_rfact *= i ;
            }

            int ncr= nfact /(rfact*n_rfact);

            System.out.println("The combination of a number is "+ncr);


        }
    }
    
}
