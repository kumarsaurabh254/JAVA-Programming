import java .util.Scanner;
public class sum {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            int sum ; 


            System.out.println("Enter the value of a:");
            int a =Sc.nextInt();
           
            System.out.println("Enter the value of b:");
             int b =  Sc.nextInt();
             
            sum = a + b  ;

            System.out.println("The sum of two number is:"+sum);
                }
    }
    
}
