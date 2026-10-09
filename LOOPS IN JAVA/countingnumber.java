import java.util.Scanner;

public class countingnumber 
{
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {

        int i = 1; 

        System.out.println("Enter the value of n:");
        int n = Sc.nextInt(); 

        while( i <= n)
        {
            System.out.println(+i);//using of while loop statement

            i++;
           
        }
    }
    }
}
