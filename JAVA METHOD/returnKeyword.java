



public class returnKeyword {

    public static int function(int time)
    {
        if(time < 12)
        {
            System.out.print("Good Morning");
        }

        else if( time > 12 && time < 18)
        {
            System.out.print("Good Evening");
        }
        else 
        {
            System.out.print("Good Night");
        }
        
        return time;
    }
    public static void main(String[] args) {
        function(-56);
        
    }
    
}
