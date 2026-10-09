//Write a program to count the number of digit in a number

import java.util.Scanner;

public class countdigit {
    public static void main(String[] args) {
       try (Scanner Sc =new Scanner(System.in))
       { 

        System.out.print("Enter the number:");
        int n = Sc.nextInt();
        
        int numberofdigit=0;

        while(n>0)
        {
           
            n= n/10;
            
            numberofdigit++;

        }
        System.out.print("The number of digit is:"+numberofdigit);
    }
    
    }
}

