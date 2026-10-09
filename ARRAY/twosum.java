public class twosum {
    public static  boolean twosum(int arr[] , int target)
    {
         int n = arr.length;
         for(int i = 0 ; i < n  ; i ++)
         {
            for(int j = i+1 ; j < n ;j++)
            {
                if(arr[i]+arr[j]==target)
                    return true;
            }
         }
         return false;
    }

    public static void main(String[] args) {
    
        //twosum(arr={12,1,2,5,3},14);
        System.out.println("two sum:");
        //calling of function
        int arr [] = {1,2,3,5,4,6}; 
        System.out.println(twosum(arr,8));
        
    }
   
}
