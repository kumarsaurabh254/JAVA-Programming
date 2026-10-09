
// import java.util.Scanner;
// public class palindrome {
//     public static void main(String[] args) {
//         try(Scanner Sc = new Scanner(System.in))
//         {
//             System.out.println("enter the number:");
//             int n = Sc.nextInt();

//             if(n<0)
//             {
//                 System.out.println("number not exist as palindrome."+n);
//             }

//             int reverse = 0 ;
//             int digit;
//             int originalvalue= n ;

            
//             while(n>0)
//             {
//                 digit = n %10;
//                 reverse =reverse*10+digit;
//                 n=n/10;
//             }

//             if(originalvalue==reverse)
//             {
//                 System.out.println("The number is palindrome."+reverse);
//             }
//             else
//             {
//                 System.out.println("Not palindrome."+originalvalue);
//             }

//         }
//     }
    
// }
import java.util.Scanner;
public class palindrome{
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
            System.out.println("Enter the number:");
            int n= Sc.nextInt();

            if(n<0)
            {
                System.out.print("The palindrome of negative number doesn't exist." +n);
            }    

                int reverse =0 ;
                int digit ;
                int originalvalue= n;

                while( n> 0)
                {
                    digit = n % 10 ;
                    reverse =reverse*10+digit;
                    n=n/10;

                }
                if(originalvalue==reverse)
                {
                System.out.println("The entered number is palindrome."+reverse);
                }

            
        }
    }

}

