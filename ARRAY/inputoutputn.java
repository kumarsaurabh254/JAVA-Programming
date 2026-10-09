
import java.util.Scanner;

public class inputoutputn {
    public static void main(String[] args) {
        try(Scanner Sc=new Scanner(System.in))
        {
            System.out.print("Enter the size of an array:");
            int n = Sc.nextInt();

            int []arr=new int[n];//array 

            System.out.print("Enter the array element:");
            for(int i = 0 ; i<n;i++)
            {
                arr[i]= Sc.nextInt();
            }

            System.out.println("The array element are:");
            for(int i =0 ;i < n ; i++)
            {
                if(arr[i]< 0)//for print only the negative value of an array

                System.out.print(arr[i]+" ");
            }
        }
    }
    
}
