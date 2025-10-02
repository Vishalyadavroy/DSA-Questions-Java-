import java.util.Scanner;

public class subarray {

public static void subarray1(int numbers[]){
    
      for(int i =0; i<numbers.length ; i++){
            int start = i;
            for(int j = i ; j<numbers.length ; j++){
                  int end = j;
                  int sum =0; /// intial for sum 
                  for(int k = start; k<=end  ; k++){
                  System.out.print(numbers[k] +" ");
                  sum = sum +numbers[k]; 
                    // conditon for the sum             
                 }
                 System.out.println("-> sum :" +sum); // output for the intital sum 

            }

            System.out.println();
      }

}





  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int numbers[] = {2,4,6,8,10};
       subarray1(numbers);
  }    
}
