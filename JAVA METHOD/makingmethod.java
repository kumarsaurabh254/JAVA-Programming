public class makingmethod {

    public static void function1()//making the function
    {
        function2();
        for(int i =0 ; i < 10 ; i ++)
        {
            System.out.print(i+" ");
        }
        System.out.println();
        function3();
    }
    public static void main(String[] args) {
        System.out.println("KA haal ba ho bhaiya.");
        function1();//calling of function

        System.out.println("jai Shree Ram Bahiya");

        function2();
        function3();
    }

    public static void function2()
    {
        System.out.println("Jai hanuman");

    }
    public static void function3()
    {
        System.out.println("Chhath puja me to ghar jana hi h");
    }
    
}
