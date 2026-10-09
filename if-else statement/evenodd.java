import java.util.Scanner;

public class evenodd 
{
    public static void main(String[] args) 
    {
       try( Scanner Sc = new Scanner(System.in)){

        System.out.print("Enter the number:");
        int number = Sc.nextInt();


        if( number  % 2 == 0)
        {
            System.out.println("The number is Even number."+number);

        }

        else

           {
            System.out.println("The number is Odd number."+number);

           }
        }
    }
    
}
