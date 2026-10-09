 import java.util.Scanner;

public class reversetriangle {

   

    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
            System.out.println("Enter the number of row: ");
            int r =Sc.nextInt();

           
            int i , j  ;

            for(i=1  ; i <= r ; i++)
            {
                for (j=1 ; j <=(r+1-i) ;j++)
                {
                    System.out.print("*");


                }
                System.out.print("\n");
            }
            

        }
    }
    
}

    

