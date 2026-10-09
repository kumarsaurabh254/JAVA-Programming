import java.util.Scanner;

public class poweratob {
    public static void main(String[] args) {
        try(Scanner Sc=new Scanner(System.in))
        {
            System.out.print("Enter the value of a:");
            double a = Sc.nextDouble();

            System.out.print("Enter the value of b:");
            double b =Sc.nextDouble();

            // int pow =1 ;

            // for(int i = 1 ;i <=b ;i++)
            // {
            //     pow *=a;
            // }
            System.out.print("The power of a raise to the power b is:"+ Math.pow(a,b));
        }
    }
    
}
