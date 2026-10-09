import java.util.Scanner;

public class powerof2 {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.println("enter the number:");
            int n = Sc.nextInt();

            if(n<= 0)
            {
                System.out.print("Even power does not exist.");

            }

            while (n% 2 ==0  )
           
            {
                n=n/2;
            }
                if(n==1)
                {
                System.out.println("Even power exist.");
                }
                else
                {
                    System.out.println("even power not exist");
                }
            

        }
    }
    
}
