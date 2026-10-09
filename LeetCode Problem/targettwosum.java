
import java.util.Scanner;
public class targettwosum {
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
            System.out.print("Enter the size of an array:");
            int n =Sc.nextInt();

            System.out.print("Enter the target sum:");
            int target =Sc.nextInt();

            int []arr =new int[n];

            //Taking input of an array
            for(int i =0 ; i < n ; i++)
            {
                System.out.print("Enter element" +(i+1)+":");
                arr[i]=Sc.nextInt();
            }

            //printing the array element 

            System.out.print("\nArray element are:\n");
            for(int i = 0 ; i < n ; i++)
            {
                System.out.println(arr[i] +" ");
            }

            //Target the sum by taking index of an array and print that index
            int i , j;
            boolean found = false;
            for( i =0 ; i < arr.length;i++)
            {
                for(j =i +1 ; j < n ; j++)
                {
                    if(arr[i]+arr[j]==target)
                    {
                        System.out.println("Indexes are:" + i + " and " + j);
                        System.out.println("values are:"+ arr[i] + " + " + arr[j]);

                        found = true;
                        break;
                    }
                }
                if(found)
                {
                    break;
                }
                
            }
            if(!found)
            {
                System.out.print("\n two element have not the sum equal to the target.");
            }
            
           
           
            
        }
    }
}