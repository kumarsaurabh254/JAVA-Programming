import java.util.Scanner;
public class pascaltriangle{

    public static int combination(int x)
    {
        int xfact= 1 ;
        for(int i=1  ; i <= x ; i ++)
        {
            xfact *= i ;
            
        }
        return xfact;
       
    }
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
              int n=Sc.nextInt();
            
              for(int i = 0 ; i <=n; i++)
              {
                for(int j = 1 ; j <= n-i ; j++)//space in the pascal triangle 
                {
                   
                    System.out.print(" " +" ");
                    
                }
                for(int j = 0 ; j <= i ; j++)
                {
                    int icj =combination(i)/(combination(j)*combination(i-j));
                    System.out.print(+icj +"   ");
                    
                }
                System.out.println();
              }

        }
    }

}