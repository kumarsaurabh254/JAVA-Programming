
import java.util.Scanner;
public class swaptwono {
    public static void main(String[] args) {
        // int temp ;
        try(Scanner Sc =new Scanner(System.in)){

            int a =Sc.nextInt();
            int b =Sc.nextInt();

            // temp = a;//using the third variable
            // a=b ;
            // b=temp;

            a= a+ b ;//this logic by using without using 3rd variable 

            b= a- b ;
            a= a-b ;

            System.out.println(a +" " +b);
        }
    }
    
}
