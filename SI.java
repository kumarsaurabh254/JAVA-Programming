
import java.util.Scanner;


public class SI 
{
    public static void main(String[] args) 
    {
        try (Scanner Sc = new Scanner (System.in)) 
        {
            System.out.print("Enter the principal amount:");
            float p =Sc.nextFloat();
            
            System.out.print("Enter the time:");
            float t = Sc.nextFloat();
            
            System.out.print("Enter the rate of intrest:");
            float r = Sc.nextFloat();
            
            float si =(p*r*t) / 100 ;
            
            
            System.out.println("The simple intrest is:" + si);
        }


        
    }
    
}
