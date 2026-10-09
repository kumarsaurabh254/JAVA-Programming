import java.util.Scanner;
public class arraysum {
    public static void main(String[] args) {
      try (Scanner Sc = new Scanner(System.in)){

        //int array[]=new int[4];
        int array[] = {1,5,3,4};
        int sum = 0 ;

        for(int i=0; i < array.length; i++)
        {
            sum = sum +array[i];
        }
        System.out.println("the value of sum is:"+sum);


        }
    }
}
