//Write a program to print the first number which is divisible by 5 and 7 by uding do while loop

import java.util.Scanner;


public class dowhilestreaminterger {

    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in)){

        int num = Sc. nextInt();
        int sum = 0;
        

        do { 
            sum = sum +num; //sum+=num
             
            num = Sc.nextInt();




        } while (num != -1);

    
    System.out.print("The sum of number is:" + sum);
    }
}
        
    
    
}
