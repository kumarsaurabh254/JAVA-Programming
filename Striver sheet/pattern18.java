import java.util.Scanner;

public class pattern18 {

      public static void main(String[] args){

            try(Scanner Sc =new Scanner(System.in)){
            System.out.println("Enter the n:");
            int n = Sc.nextInt();

            pattern(n);
            }

        }

    public static void pattern(int n){
         char ch ='A';

           
        for(int i =1 ; i<=n ;i++)
        {
             ch -=i;
            for(int j = 1 ;j <= i;j++)
            {
                System.out.print((char)'A'+n-i);
            }
            System.out.println();
        }

         
    }
    
}
