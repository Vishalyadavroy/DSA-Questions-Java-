import java.util.*;
public class sum_of_natural{
      public static void main(String arg[]){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the value of the N: ");
            int n = sc.nextInt();
            int counter = 1;
            int sum =0;
            while(counter<n){
                  System.out.println(counter);
                  sum = sum + counter;
                  counter++;
            }
           System.out.println(sum);
      }
}

