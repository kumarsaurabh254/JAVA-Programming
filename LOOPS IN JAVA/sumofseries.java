// Find the sum of series: 1-2+3-4+5-.......n

import java.util.Scanner;


public class sumofseries {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.println("Enter the number of turn so that the series will occur:");
            int n = Sc.nextInt();

            int sum = 0 ;
            int i=1;

            while(i<=n)
            {
                if(i % 2==0)
                {
                    sum = sum - i;
                    
                }
                else
                {            
                        sum =sum + i ;
                }
                  i++;

            }
             System.out.println("The sum of the series will be:"+sum);

        }
    }
    
}
