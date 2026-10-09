import java.util.Scanner;
public class productarray{
    public static void main(String[] args) {
      try (Scanner Sc = new Scanner(System.in)){

        //int array[]=new int[4];
        int array[] = {1,5,3,4};
        int product = 1 ;

        for(int i=0; i < array.length; i++)
        {
            product = product *array[i];
        }
        System.out.println("The value of product of array element:" +product);


        }
    }
}
