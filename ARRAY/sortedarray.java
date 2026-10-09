import java.util.Scanner;
public class sortedarray {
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
             for(int i = 0 ; i <arr.length;i++)
             {
                System.out.print(arr[i] +" ");
             }
             for(int i=1 ;i <arr.length ;i ++)
             {
                if(arr[i-1]>arr[i])
                {
                    System.out.println("The array are sorted.");
                }
                else{
                    System.out.println("Array are not sorted.");
                }
             }

        }
    }

           
}
