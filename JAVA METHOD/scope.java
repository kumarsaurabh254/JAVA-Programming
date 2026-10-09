class algebra{
    int a = 10 ; 
    int b = 4;

    int add()
    {
        return a+ b ;
    }

}

public class scope {
    public static void main(String[] args) {
        algebra obj =new algebra();
       obj. add();
       System.out.println(obj.add());
        
        
        
    }

    
}
