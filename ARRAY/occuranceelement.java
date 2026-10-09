import java.util.Scanner;

public class occuranceelement {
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

            System.out.println("\nEnter the element to find for the occurance:");
            int x=Sc.nextInt();

            int count =0 ;
            for(int i = 0 ; i< arr.length ;i++)
            {
                if(arr[i]==x)
                    count ++;
                 
            }
            System.out.println("The occurance of the element is:"+count);
            
           
        }
    }
    
}
//question is count the number of occurances of a particular element X