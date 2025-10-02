import java.util.Scanner;

public class kadansAlgo_maxsumsubarray {



      public static void kadan(int numbers[]){
            int curr = 0;
            int maxsum = Integer.MIN_VALUE;

            for(int i=0; i<numbers.length ; i++){
                  curr = curr+numbers[i];
                  if(curr<0){
                        curr =0;
                  }

                  maxsum =Math.max(curr,maxsum);
            }
            System.out.println("our max subarry sum is :"+maxsum);
      }
          
      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int numbers[] = {-2,-3,4,-1,-2,1,5,-3};

            kadan(numbers);
      }
}
