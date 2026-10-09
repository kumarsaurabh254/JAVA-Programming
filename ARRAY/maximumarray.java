import java.util.Scanner;

public class maximumarray {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in)){
        int [] arr={1,5,6,2,4,-8,-95,56};
         int max =arr[0];
         
        for( int i = 0 ; i< arr.length; i++)
            {
               
            if(max < arr[i])
            {
                max=arr[i];
                
            }
           
        }
         System.out.println(max);
    }
    
}
}


//using function the same code to find the maximum of an array
