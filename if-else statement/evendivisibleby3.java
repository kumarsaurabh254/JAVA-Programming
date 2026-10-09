
import java.util.Scanner;
public class evendivisibleby3 
{
    public static void main(String[] args) {
        
        Scanner Sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int num = Sc.nextInt();

        if(num % 2 == 0 && num % 3 == 0)
        {
            System.out.println("Enter number is even and divisible by 3.");

        }

        else{
            System.out.println("Enter number is not fulfill the condition.");
        }
        Sc.close();

    }
    
}
