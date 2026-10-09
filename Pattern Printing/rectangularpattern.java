import java.util.Scanner;

public class rectangularpattern {
    public static void main(String[] args) {

        try(Scanner Sc = new Scanner(System.in)){

            System.out.print("Enter the number of row:");
            int r =Sc.nextInt();

            System.out.print("Enter the number of column:");
            int c = Sc.nextInt();


        
        int i , j  ;

        for(i=1 ; i <= r ;i++)//row
        {
            for(j=1 ;j<= c ;j++)//column
            {
                System.out.print("*");
            }
            System.out.println();//this is for new line
        }
        
    }
}
    
}
