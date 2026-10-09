import java.util.Scanner;

public class arraybasics {
    public static void main(String[] args) {

    try(Scanner Sc=new Scanner(System.in)){
        // int arr[]={12,1,2,3,65,45,768,8292};

        // System.out.println("The array element:"+arr[3]);

        // //updating array element - Mutability
        // arr[4]=7449;
        // System.out.println(arr[4]);

        //Printing the array element
        // System.out.println(arr[0]);
        // System.out.println(arr[1]);
        // System.out.println(arr[2]);
        // System.out.println(arr[3]);
        // System.out.println(arr[4]);
        // System.out.println(arr[5]);
        // System.out.println(arr[6]);//this is not good way to print the array of the element

        // for(int i= 0 ;i <8;i++)
        // {
        //     System.out.print(+arr[i] +" ");
        // }
        // System.out.println();//This is used for craeting the new line

        // System.out.println(arr.length);

        //Default value

        // int saurabh[]=new int[7];
        // for(int i=0 ; i< saurabh.length;i++)
        // {
        //     System.out.print(saurabh[i] +" ");
        // }

        //Taking input from user

        int ram[]=new int[5];
        System.out.println("Enter the element of an array:");
        for(int i=0 ;i<ram.length;i++)
        {
            ram[i]=Sc.nextInt();
            
        }
        System.out.println("The array element are:");
        for(int i =0 ; i<ram.length;i++)
        {
            System.out.print(2*ram[i]+ " ");//if we want to print the double of the input
             
        }


    }
}
    
}
