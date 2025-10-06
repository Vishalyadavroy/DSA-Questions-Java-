import java.util.Scanner;

public class even_odd {

      public static void oddEven(int n){
      
            int bitMask = 1;
            if( (n & bitMask) == 0){
                  System.out.println("Even number");
            }
            else{
                  System.out.println("Odd Number");
            }
      }
      public static void main(String[] args) {
       oddEven(3);
       oddEven(6);
       oddEven(13);
       oddEven(23);     
      }
}
