import java.util.Scanner;

public class fib {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.print("Enter the number:");
            int n = Sc.nextInt();

            int fib0 =0 ;
            int fib1 = 1 ;   

            // if(n==0)
            // {
            //     System.out.print("the fibonnaci number of 0 is 0"+n);

            // }
            for(int i = 1 ; i <= n ; i++)
            {
                System.out.println("the fibonnaci series:" +fib0 +" ");
                int fib =fib0 +fib1;
                fib0=fib1;
                fib1=fib;

                
               
            }

            

        }
}    
}
