import java.util.Scanner;

public class hw2seaching {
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

            System.out.print("Enter the element to be search:");
            int element=Sc.nextInt();

            boolean found =false;

            
            for(int i =0 ; i < arr.length ; i++)
            {
                if(element==arr[i])
                {
                    found = true ;
                    break ;
                }
            }
            if(found)
            {
                System.out.println("The element is found.");
            }
            else{
                System.out.println("The element is not found.");
            }
        }
    }
    
}

