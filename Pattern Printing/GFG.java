import java.util.Scanner;
class GFG5 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in))
        {
        System.out.println("Enter the number:");
        int n = sc.nextInt();

        // code here
        int i ;
        int result;
        for(i =1 ; i <= 10 ; i++)
        {
            result=n*i;
            System.out.print(" "+result);
        }
    }
}
}
    
//geeksforgeeks question to find the table of number