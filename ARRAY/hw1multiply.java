
import java.util.Scanner;
public class hw1multiply {
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
            
            System.out.print("Enter the size of array:");
            int n =Sc.nextInt();

            int arr[]=new int[n];


            System.out.print("Enter the array element:");
            for(int i =0 ; i< arr.length;i++)
            {
                arr[i]=Sc.nextInt();
            }
            System.out.print("The array element are:");
            for(int i =0 ; i < arr.length ; i++)
            {
                if(i%2==0){
                System.out.print(arr[i]+10 +" ");
            }
            else if(i % 2 != 0)
            {
                System.out.print(arr[i]*2 +" ");
            }
        }
    }
    
}
}
