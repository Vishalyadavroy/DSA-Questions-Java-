import java.util.Scanner;

public class largestelement{


      public static int  largest(int matrix[][] ){
            int largest = Integer.MIN_VALUE;
            for(int i =0; i<matrix.length; i++){
                  for(int j =0 ; j<matrix.length;j++){
                       largest = Math.max(largest ,matrix[i][j]);
                        }
                  }
                  return largest;
            }
           
      

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
      int matrix[][] = new int[3][3];
      int n = matrix.length ;
      int m = matrix[0].length;
      
       for(int i =0 ; i<n ; i++){
            for(int j=0; j<m ;j++){
                  matrix[i][j] = sc.nextInt();
            }
      }


      for(int i =0; i<matrix.length ;i++){
            for(int j=0; j<matrix.length ;j++){
            System.out.print(matrix[i][j] +" " );
      }

      System.out.println();
      }
      System.out.println(largest(matrix));
} 

}
