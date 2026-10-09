import java.util.Scanner;

public class hollowrectangularpattern {
    public static void main(String[] args) {

        try(Scanner Sc = new Scanner(System.in)){

            System.out.print("Enter the number of row:");
            int r =Sc.nextInt();

            System.out.print("Enter the number of column:");
            int c = Sc.nextInt();


        
        int i , j  ;

        for(i = 1 ; i <= r ; i++)
        {
            for(j = 1  ;  j <=c ;  j++)
            {
                if(i == 1 || i == r || j ==1 || j== c)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");

                }
               
            }
             System.out.print("\n");
        }
        }

    }
}


