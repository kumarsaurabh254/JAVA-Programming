
import java.util.Scanner;
public class waterbottle {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in))
        {
            

            System.out.println("Enter the nummber of full bottle:");
            int numBottle=Sc.nextInt();
            System.out.println("Enter the nummber of excahnge bottle:");
            int numExchange=Sc.nextInt();

            int max = numBottle;
            int emptyBottle =numBottle;

            while(emptyBottle>=numExchange)
            {
                int newBottle = emptyBottle / numExchange;
                max = max +newBottle;

                emptyBottle=newBottle+(emptyBottle % numExchange);
            }
            System.out.println("The maximum no of bottle is:"+max);


        }
    }
    
}
