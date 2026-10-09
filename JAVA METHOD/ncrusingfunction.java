import java.util.Scanner;

public class ncrusingfunction {

    public static int fact(int x)
    {
        int xfact= 1 ;

        for(int i = 1 ;  i<= x ; i++)
        {
            xfact *= i ;
        }
        return xfact ;
    }

    public static void main(String[] args) {
       try(Scanner Sc = new Scanner (System.in))
       {
        System.out.print("Enter the value of n:");
        int n = Sc.nextInt();

        System.out.print("Enter the value of r:");
        int r = Sc.nextInt();

        // int nfact=fact(n);//calling of function replace x by n

        // int rfact=fact(r);

        // int n_rfact =fact(n-r);
        // int ncr=nfact/(rfact*n_rfact);

        int ncr =fact(n)/(fact(r)*fact(n-r));

        System.out.println("The combination of number is "+ncr);
       }

        
    }
    
}