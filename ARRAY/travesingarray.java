import java.util.Scanner;

public class travesingarray {
    public static void main(String[] args) {
        try(Scanner Sc = new Scanner(System.in)){
            int arr[]={1,3,4,5,6,78,89,45,45};

            int ans= 78 ;
            for(int i=0 ; i < arr.length;i++)//linear searching
            {
                if(arr[i]==ans)
                {
                    ans = i;
                    break;
                }
            }
            System.out.println("Found the element at index no:"+ans);
        }
    }
    
}
