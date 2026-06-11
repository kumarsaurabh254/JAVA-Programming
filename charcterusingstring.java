
import java.util.Scanner;

public class charcterusingstring 
{
    public static void main(String[] args) 
    {
        try (Scanner Sc = new Scanner(System.in)) 
        {
            System.out.println("Enter the Character:");
            char ch = Sc.next().charAt(0);
            
            System.out.println("The Character is:" + ch);
        }
    }
   
    
}
