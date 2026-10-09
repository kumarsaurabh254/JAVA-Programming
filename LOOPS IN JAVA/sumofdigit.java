import java.util.Scanner;

public class sumofdigit {
    public static void main(String[] args) {
        try (Scanner Sc = new Scanner(System.in))
        {
            System.out.print("Enter the number:");
            int n =Sc.nextInt();

            int sumofdigit = 0; 

            while(n>0)
                {
                    sumofdigit= sumofdigit+ n%10;
                    n=n/10;

                }
                System.out.println("The sum of digit of anumber is:"+sumofdigit);
            


        }
    }
    
}
