import java.util.*;
import java.util.Collections;
import java.util.Arrays;
public class inbuilt_collection{
      
      public static void arrayprint( Integer arr[]){
      for(int i=0; i<arr.length;i++){
        System.out.print(arr[i] + " ");
      }
      System.out.println();
}

      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Integer arr[] = {5,4,8,2,9,1};
         
            // Arrays.sort(arr,Collections.reverseOrder());
            Arrays.sort(arr, 0 ,3,Collections.reverseOrder());
            arrayprint(arr);
            
      }
}
