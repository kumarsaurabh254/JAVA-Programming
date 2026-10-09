import java.util.Scanner;
public class takinginput {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in)){

            System.out.print("Enter the size of an array:");
            int n =Sc.nextInt();
            int arr[]=new int[n];//representation of an array

            for(int i =0 ;i < n ;i++)//taking the array input from user
            {
                arr[i]=Sc.nextInt();

            }
             System.out.println("The array element are:");
            for(int i =0 ; i< arr.length ;i++)//for printing the array element of an array
            {
               
                System.out.print(+arr[i] +" ");
            }



        }
    }
    
}
