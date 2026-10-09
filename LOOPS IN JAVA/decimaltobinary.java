import java.util.Scanner;

public class decimaltobinary {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.println("Enter the Binary number:");
            int decimal_num =Sc.nextInt();

            int pow = 1 ;//power of 10
            int ans = 0 ; //binary number

            while(decimal_num > 0 )
            {
                int parity = decimal_num% 2 ;
                ans = ans+(parity * pow);
                pow = pow* 10 ;
                decimal_num = decimal_num / 2 ;

            }
            System.out.println("The Decimal number is:"+ans);
        }
    }
    
}
