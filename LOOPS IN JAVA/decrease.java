import java.util.Scanner;

public class decrease {
    public static void main(String[] args) {
        
        try(Scanner Sc = new Scanner(System.in)){


            System.out.print("Enter the number:");
            int x= Sc.nextInt();
            while(x >= 0)
            {
                System.out.println(+x);
                x--;
            }
        }
    }
    
}
