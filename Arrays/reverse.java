import java.util.Scanner;

public class reverse {
      // logic reverse mai start index and last index lo then swap kar do then start index increase and last index decrease 
  public static void reverse(int numbers[]){
      int start = 0 ; 
      int end = numbers.length-1;

      while(start < end){
            //swap the numbers 
            int temp = numbers[end];
            numbers[end] = numbers[start];
            numbers[start] = temp;
            start++;
            end--;

      }
  }

      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int numbers[] = {5 ,10 ,15 ,20 ,25 , 30 };
            reverse(numbers);
                 // print the array 
      for(int i=0; i<numbers.length ; i++){
      System.out.println(numbers[i] + " ");
      }

      System.out.println();
      }
}



//reverse the string in the form of array
import java.util.Scanner;

public class reverse {
      // logic reverse mai start index and last index lo then swap kar do then start index increase and last index decrease 
               public static void reverse(String arr[]){
                  char start =0; 
                  char end = (char) (arr.length-1);

                  while (start < end){
                        String temp = arr[end];
                        arr[end] = arr[start];
                        arr[start] = temp;

                        start++;
                        end--;
                  }
               }
public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String arr[] = {"vishal yadav" };

      reverse(arr);
      for(int i =0; i<arr.length ;i++){
            System.out.print(arr[i] + " ");
      }
      System.out.println();

}     


}