//Write a program to print the sum  stream of number taken by the user

import java.util.Scanner;
public class streamofinterger {

    public static void main(String[] args) {
       try( Scanner Sc =new Scanner(System.in))
       {

        System.out.print("Enter the number:");
        int num = Sc.nextInt();

        int sum = 0 ;

        while(num != -1)
        {
           sum = sum + num ;
           num = Sc.nextInt();
        }
         System.out.println("The sum is:" + sum);

    }
}
    
}
