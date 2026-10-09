//Reverse the digit of a number

import java.util.Scanner;
public class reversethedigit {
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
            System.out.println("Enter the number:");
            int n = Sc.nextInt();

            int reverse = 0;
            int digit ;

             while(n>0)
             {
                digit = n % 10 ;
                reverse = reverse*10 + digit ;
                
                n = n /10 ;

             }
             System.out.println("The reverse the digit of a number is:"+reverse);

             
        }
    }
    
}
