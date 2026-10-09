 import java.util.Scanner;

 class Algebra{
    int[] maths(int a , int b)
    {
        int sum= a + b ;
        int sub = a - b ;
        int mul = a* b ;
        int div = a / b;

        return new int[]{sum , sub ,mul,div};
        
    }

}

public class mathoperation {
    public static void main(String[] args) {
        Algebra obj = new Algebra();

        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.println("Enter the value of a:");
            int a = Sc.nextInt();

            System.out.println("Enter the value of b:");
            int b = Sc.nextInt();

            // int sum =obj.maths(a , b);
            // System.out.println(sum);

            // int sub =obj.maths(a , b);
            // System.out.println(sum);

            // int sum =obj.maths(a , b);
            // System.out.println(sum);

            // int sum =obj.maths(a , b);
           // System.out.println(sum);
        }
        
    }
    
}
