import java.util.Scanner;
 public class raisepower {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.println("ENter the valuie of a:");
            int a = Sc.nextInt();

            System.out.println("Enter the value of b:");
            int b = Sc.nextInt();
            


            int result = 1 ;
            for(int i =1 ; i<= b ;i++)
            {
                result = result *a ;
            }
            System.out.println("The value of a raise to the power b:"+result);


        }
    }
    
}
