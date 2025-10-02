import java.util.*;
public class prime_number {
      public static void mian(String args[]){
            Scanner sc = new Scanner(System.in);
            int div = 2;
            int n=sc.nextInt();
            if(div<n){
                  if(n%div==0){
                        System.out.println("Not a prime number");
                  }
                  div++;
            }
            else{
                  System.out.println("Prime Number");
            }

      }
}
