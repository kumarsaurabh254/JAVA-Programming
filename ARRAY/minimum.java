
import java.util.Scanner;

public class minimum {
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
            System.out.println("Enter the size of an array:");
            int n =Sc.nextInt();
            int []arr=new int[n];

            int i ;

            System.out.println("Enter the array element:");
            for(i = 0 ; i <arr.length ;i++)
            {
                arr[i]=Sc.nextInt();
            }
            System.out.println("The array element are:");
            for(i = 0 ; i < arr.length ; i++)
            {
                System.out.print(arr[i]+" ");
            }
            System.out.println();

            int min =arr[0];

            for(i =  0 ; i < arr.length ; i++)
            {
                if(arr[i]<min)
                min=arr[i];
            }
            System.out.println("The minimum element of an arary is:"+min);
        }
        
    }
    
}
