package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Arrayss arr =new Arrayss();
       // int []numbers=new int[6];
        int []numbers2={1,8,4,2,5,78};

       int result= arr.linearSearch(numbers2,3);

       if(result!=-1)
        System.out.println("Found at index:"+result);
       else
           System.out.println("value not found");




//        arr.input(numbers);
       //arr.update(numbers2,6,99);
//       arr.shift_Left_delete(numbers2,2);
//        arr.shift_Left_delete(numbers2,2);
//
//        arr.traversal(numbers2);



      //  numbers[2]=9;
       // arr.reverse_traversal(numbers2);





//        System.out.println(Arrays.toString(numbers));
//        System.out.println(Arrays.toString(numbers2));

    }
}
