
import java.util.Scanner;
public class reversearry {
    public static void main(String[] args) {

        try(Scanner Sc=new Scanner(System.in)){

            System.out.print("Enter the size of an array:");
            int n =Sc.nextInt();

           int arr[]=new int[n];

           System.out.println("Enter the array element:");
           for(int i = 0;i<arr.length;i++)
           {
             arr[i]=Sc.nextInt();
            
           }
           System.out.print("The arry element are:");
           for(int i =0 ;i< arr.length;i++)
           {
            System.out.print(arr[i] +" ");
           }

           //Reverse of an array

           
            

        }
        
        
    }
    
}
