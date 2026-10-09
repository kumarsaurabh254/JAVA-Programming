import java.util.Scanner;
public class divisbleby3or5 {
    public static void main(String[] args) {
        

        Scanner Sc =new Scanner(System.in);

        System.out.println("Enter the number:");
        int num = Sc.nextInt();

        if(num %3 == 0 || num % 5 == 0)
        {
            System.out.println("Enter number is either divisible by 3 or 5 or may be both.");

        }

        else 
        {
          System.out.println("Enter number is not fullfill the condition.");

        }
        Sc.close();
    }
    
}
