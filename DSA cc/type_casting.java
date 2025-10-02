
import java.util.*;
public class type_casting {
      public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
      
        int n = sc.nextInt();
        int div = 2;

        while (div < n) {                 // Step 3: check divisors
            if (n % div == 0) {           // Step 4: check divisibility
                System.out.println("Not a prime number");
                return;                   // Exit
            }
            div = div + 1;                // Increase divisor
        }

        System.out.println("Prime Number"); // If no divisor found
    }
}

      