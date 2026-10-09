import java.util.Scanner;

public class sum2 {
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {

            System.out.print("Enter the value of a:");//taking the input from the user 
            int a=Sc.nextInt();

            System.out.print("Enter the value of b:");
            int b = Sc.nextInt();

            int sum ;
            sum = a + b ;

            System.out.print("The sum of a and b will be="+sum);

        }
        
    }
    
}
