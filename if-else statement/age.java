import java.util.Scanner;
public class age
{
    public static void main(String[] args) {
        
        try (Scanner Sc = new Scanner(System.in)) {
            System.out.println("Enter the human age:");
            int age = Sc.nextInt();
            if( age < 12)
            {
                System.out.println("child");
            }
            else if( 12 < age  &&  age <= 18)
            {
                System.out.println("Teenager");
            }

            else if(age > 18)
            {
                System.out.println("Adult");

            }
        }

    }
    
}
