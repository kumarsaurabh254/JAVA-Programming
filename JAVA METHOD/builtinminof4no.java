
import java.util.Scanner;
public class builtinminof4no {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.println("Enter the value a:");
            int a = Sc.nextInt();

            System.out.println("Enter the value of b:");
            int b = Sc.nextInt();

            System.out.println("Enter the value of c:");
            int c = Sc.nextInt();

            System.out.println("Enter the value of d:");
            int d = Sc.nextInt();

            System.out.println(Math.max(a,Math.max(b,Math.max(c,d))));

            System.out.println(Math.min(a,Math.min(b,Math.min(c,d))));
        }
    }
    
}
