
import java.util.Scanner;
public class reversenumber {
    public static void main(String[] args) {
      try( Scanner Sc = new Scanner(System.in))
{
        System.out.print("Enter the number:");
        int n = Sc.nextInt();

        int i;
         
        for(i = n ; i >= 1 ; i--)
        {
            System.out.println(+i);
            
        }

    }
}
}
