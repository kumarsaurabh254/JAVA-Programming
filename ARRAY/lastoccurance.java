 import java.util.Scanner;
public class lastoccurance {
   
    public static void main(String[] args) {
        try(Scanner Sc =new Scanner(System.in))
        {
            System.out.print("Enter the size of an array:");
            int n =Sc.nextInt();
            
            int arr[]=new int[n];

            //taking input from user i.e, array element
            for(int i = 0 ; i <arr.length; i++)
            {
                arr[i]=Sc.nextInt();
            }

            //printing the user element of an array
            System.out.println("The array element are:");
            for(int i =0 ; i<n ; i++)
            {
                System.out.print(arr[i] +" ");
            }

            System.out.println("\nEnter the element to find for the lastoccurance:");
            int x=Sc.nextInt();

            int lastindex = -1 ;
            for(int i = 0 ; i< arr.length ;i++)
            {
                if(arr[i]==x)
                    lastindex = i;
                    
                 
            }
            
            System.out.println("The lastoccurance of the element is:"+lastindex);
            
           
        }
    }
    
}
    

