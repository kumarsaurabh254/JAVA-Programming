public class multiandaddofarray {

    public static void array(int []arr)//using function
        {
            for(int i = 0 ;i <arr.length ;i++)
            {
                System.out.print(arr[i]+" ");
            }
        }
    public static void main(String[] args) {
        int arr[]={5,4,2,3,55,8};
        array(arr);//function calling

        System.out.println();//new line 

        for(int i =0 ;i <arr.length;i++)
        if(i % 2 ==0) 
        {
            arr[i]=arr[i]+10;
        }
        else{
                arr[i]=arr[i]*2;
        }
        array(arr);//again calling of function for printing 

        
    }
    
}
