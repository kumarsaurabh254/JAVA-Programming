//Write a program to print the sum of first n natural number\


import java.util.Scanner;

public class sumofnaturalnum {

    public static void main(String[] args) {
        
        try(Scanner Sc = new Scanner(System.in))
        {
            
        int sum = 0 ;

        int i =1 ;

        System.out.println("Enter the number:");
        int n = Sc.nextInt();

        while(i <=  n)
        {
            sum = sum + i;
            i++;

        }
         System.out.println("The sum of n natural number is:"+sum);      

    }
}
    
}
