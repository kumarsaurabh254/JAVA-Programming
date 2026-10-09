
import java.util.Scanner;

public class sum 
{
    public static void main(String[] args)
     {
        
        Scanner Sc = new Scanner(System.in);

        System.out.print("Enter the first number:");
        int firstnum = Sc.nextInt();

        System.out.print("Enter the second number:");
        int secondnum = Sc.nextInt();

        int sum = firstnum + secondnum;

        System.out.println("The sum of two number is:" + sum);
         Sc.close();
       
      
    }
    
}
