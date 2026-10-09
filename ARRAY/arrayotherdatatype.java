public class arrayotherdatatype {
    public static void main(String[] args) {
        char[]arr=new char[26];
        for(int i = 0 ; i < arr.length ; i ++)
        {
           arr[i]=(char) ('a' +i);
        }
        for(int i = 0 ; i < arr.length ; i ++)
        {
           System.out.print(arr[i]+ " ");
        }

        String[] x={"saurabh","rahul"};
        for (int i = 0; i < arr.length; i++)
        {
        
        System.out.print(x[i]+" ");
        }
}
}
