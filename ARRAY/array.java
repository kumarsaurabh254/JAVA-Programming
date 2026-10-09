public class array {
    public static void main(String[] args) {
        int []age=new int[4];//representation of  1D array
       // int [][]matrix=new int[4][3];//representation of 2D array
        //int []array={1,2,3,4,5};//length of an array
        age[0]=1;
        age[2]=56;
        age[1]=11;
        age[3]=12;

//         System.out.println(age[0]);
//         System.out.println(age[4]);
        // matrix[1][1]=12;
        //   matrix[1][2]=15;
        //     matrix[1][1]=123;//array position can one value at a time so that the noutput will be 123

        // System.out.println(matrix[1][1]);
        // System.out.println(array.length);
        for(int i=0 ; i <age.length;i++)//instead of size we can use length operation of an array
        {
            System.out.println(age[i]);
        }
        for(int a : age){
            System.out.println(a);//for each loop
        }

       int i=0;
        while(i<4)
        {
            System.out.println(age[i]);
            i++;
        }

    }
    
    }
    
