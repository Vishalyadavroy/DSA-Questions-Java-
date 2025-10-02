import java.util.Scanner;

public class pairs {
          
      public static void pairs(int arr[]){

            int tp =0;
            for(int i= 0; i<arr.length ; i++){
                  int curr = arr[i];

                  //print piar next number
                  for(int j = i+1 ; j<arr.length; j++){
                    System.out.print("(" +curr + "," +arr[j] +")");
                    tp++;
                  }
                  System.out.println();

            }
            System.out.println("Total pairs :" +tp);
      }

      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in); 

            int arr[] = {10 ,20 , 30 ,40 ,50 };
             pairs(arr);
      }
}
