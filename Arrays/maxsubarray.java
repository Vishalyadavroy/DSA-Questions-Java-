import java.util.Scanner;

public class maxsubarray {

      public static void maxsubarray1(int numbers[]){
            int maxsum = Integer.MIN_VALUE;
            int currtsum = 0;


            for(int i = 0 ; i<numbers.length ; i++){
                  int start = i;
                  for(int j = i ; j<numbers.length ; j++){
                        int end = j;
                        currtsum =0;
                        for(int k = start ; k<=end ; k++){
                              System.out.print(numbers[k]+" ");
                            currtsum = currtsum+numbers[k];
                        }
                        System.out.println("-> sum:" +currtsum);
                      if(maxsum < currtsum){
                        maxsum =currtsum;
                      }
                      
                  }
           System.out.println();

            }
   System.out.println("Maximun Sum:" +maxsum);
      }
      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int numbers[] = {2 ,4 ,6,8,10};
            maxsubarray1(numbers);
      }
}

