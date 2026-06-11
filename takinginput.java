import java.util.Scanner;

public class takinginput {

    public static void main(String[] args) {
        try (Scanner Sc = new Scanner(System.in)) {
            System.out.print("Enter the name:");
            String name = Sc.nextLine();

            System.out.println("The name is:" + name);
        }

        // System.out.print("Enter your lucky number:");
        // int num = Sc.nextInt();

        // System.out.println("The lucky number is:"+ num);


        


    }
}
