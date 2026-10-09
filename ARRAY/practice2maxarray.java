public class practice2maxarray {
    public static void main(String[] args) {
        int arr[]={10,20,1,5,3,2};

        int max=Integer.MIN_VALUE;
        int secmax=Integer.MIN_VALUE;

        for(int i =0 ; i <arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }

        for(int i =0 ;i <arr.length;i++)
        {
            if(arr[i]>secmax && arr[i]!=max)
            {
                secmax=arr[i];
            }
            
    
}

    System.out.println("The maximum element of an array:"+max);
    System.out.print("The second maximum element of an array:"+secmax);
        }
    
}
