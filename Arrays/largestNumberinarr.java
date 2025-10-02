import java.util.Scanner;

public class largestNumberinarr {

      public static int getLargestNumber(int numbers[]){
            int largestN = Integer.MIN_VALUE;

            for(int i = 0; i<numbers.length ; i++){
                  if(largestN < numbers[i])
                  largestN = numbers[i];

            }
            return largestN;
      }

       public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int numbers[] = {10 ,20 ,40 ,10 ,200,5};

            System.out.println("This is the largest Number " +getLargestNumber(numbers));
       }
      }

