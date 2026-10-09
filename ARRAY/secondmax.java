public class secondmax {
    public static void main(String[] args) {
        int arr[] = {12,3,6,45,22};

        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;

        //Calculation to find the first maximum element of an array
        for(int i = 0;i<arr.length;i++)
        {
            if(arr[i]>max)
                max=arr[i];
        }

        //now for second maximum 

        for(int i = 0 ; i  < arr.length ; i++)
        {
            if(arr[i]>smax && arr[i]!= max)
                smax=arr[i];
        }

        System.out.println("The maximum element is:"+max);
        System.out.println("The second maximum element is:"+smax);

    }
    
}

