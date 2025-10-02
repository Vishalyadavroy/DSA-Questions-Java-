import java.util.Scanner;

public class largest_number {
                 
      public static void largest_number1(int arr[]){
            int largest = Integer.MIN_VALUE;
            for(int i =0 ; i<arr.length; i++){
                  largest = Math.max(largest , arr[i]);
               
            }
            System.out.println(largest);
      }

      
 

      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int arr[] = {8,7,10,12,50,80};
            largest_number1(arr);
           
      }
}
