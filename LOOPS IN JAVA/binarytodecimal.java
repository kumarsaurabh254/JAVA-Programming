
import java.util.Scanner;
public class binarytodecimal {
    public static void main(String[] args) {
        
        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.println("Enter the binary number:");
            int binary_num = Sc.nextInt();
            int unitdigit;

            int ans = 0;//converted decimal number
        
            int pow = 1 ;//power of 2

            while(binary_num > 0)
            {
                unitdigit = binary_num%10;

                ans = ans +(unitdigit*pow);

                binary_num = binary_num/10;

                pow =pow * 2;


            }
            System.out.println("The decimal is:"+ans);
        }
    }
    
}
