import java.util.Scanner;

public class bonusquestion {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            System.out.print("Enter the size of an array:");
            int n = Sc.nextInt();

            int arr[] = new int[n];

            for(int i =0 ; i < n; i++)
            {
                arr[i]= Sc.nextInt();
            }
            for(int i =0 ; i< arr.length ; i++)
            {
                System.out.println("The array elememt are:" +arr[i] +" ");
            }

        }
    }
    
}
