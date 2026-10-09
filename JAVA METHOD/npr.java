import java.util.Scanner;
public class npr {

    public static int fact(int x)
    {
        int fact = 1 ;
        for(int i =1  ; i <= x ; i++)
        {
            fact *= i ;
        }
        return fact;
    }
    public static void main(String[] args) {
        try(Scanner Sc=new Scanner(System.in))
        {
            int n = Sc.nextInt();
            int r = Sc.nextInt();

            int npr =fact(n)/fact(n-r);
            System.out.print("The permutation of number is "+npr);
        }
    }
    
}
