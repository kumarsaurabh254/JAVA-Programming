
import java.util.Scanner;
public class swapnumber {

    public static void swap(int a ,int b)
    {
        int temp =a  ;
        a = b ;
        b= temp ;
        System.out.println("After swapping "+ a +" " + b);

    }
    public static void main(String[] args) {
        int temp;
        try(Scanner Sc=new Scanner(System.in)){

        System.out.print("Enter the first number:");
        int a = Sc.nextInt();

        System.out.print("Enter the second number:");
        int b = Sc.nextInt();

        swap(a,b);

        

    }
}
    
}
