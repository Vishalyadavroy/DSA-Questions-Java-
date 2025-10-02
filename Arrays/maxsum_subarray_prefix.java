import java.util.Scanner;

public class maxsum_subarray_prefix {

public static void prefixapproach(int arr[]){

      int maxsum = Integer.MIN_VALUE;
      int currtsum = 0;
      int prefix[] = new int[arr.length];

     prefix[0] = arr[0];
     for(int i=1 ; i<prefix.length ;i++){
      prefix[i] =  prefix[i -1] + arr[i] ;
     }

      for(int i = 0 ; i<arr.length;i++){
            int start = i; 
            for(int j = i ; j<arr.length;j++){
                  int end = j;
                 

                  currtsum =start==0 ?prefix[end] : prefix[end] -prefix[start-1] ;
                  if(maxsum <currtsum){
                        maxsum = currtsum;
                  }

            }
      }
System.out.println("max sum ="+maxsum);
}

      public static void main(String[] args) {
            Scanner Sc = new Scanner(System.in);
            int arr[] = {1 ,-2 ,6 , -1,3};

            prefixapproach(arr);
      }
}
