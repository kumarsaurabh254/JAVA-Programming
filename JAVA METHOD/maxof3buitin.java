//Take the input of 3 number & print the greatest of them using buitin function

//Finding the maximum of three number using the built in function in java 

import java.util.Scanner;
public class maxof3buitin {
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
           
            System.out.print("Enter the value of a:");
            int a = Sc.nextInt();
            System.out.print("Enter the value of b:");
            int b = Sc.nextInt();
            System.out.print("Enter the value of c:");
            int c = Sc.nextInt();

            System.out.println(Math.max(a,Math.max(b,c)));
            System.out.println(Math.min(a,Math.min(b,c)));
        }
    }
    
}
