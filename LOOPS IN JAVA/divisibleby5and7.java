//Write the program to print the first number which is divisible by both 5 and 7 


public class divisibleby5and7 {

    public static void main(String[] args) {
        

        
        int num =1 ;
         
        while(num < 100)
            
        {
           
            if(num % 5 ==0 && num % 7 ==0)
            {
                System.out.println("The number is found:" +num);

            }
           num++;
            

        }
    }
    
    
}
