import java.util.Scanner;

public class getbit {

      public static int getbits(int n , int i ){
            int bitMask = 1 << i;

            if( (n & bitMask) == 0){
                  return 0;
            }
            else{
                  return 1;
            }
      }
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.println(getbits(10, 2));
  }      
}
