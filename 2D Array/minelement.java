import java.util.Scanner;

public class minelement {

      public static int minelement1(int matrix[][]){
            int minimumElement = Integer.MAX_VALUE;
            for(int i =0 ; i<matrix.length ;i++){
                  for(int j=0; j<matrix.length ;j++){
                        minimumElement = Math.min(minimumElement, matrix[i][j]);

                  }
            }
            return minimumElement;
      }
      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int matrix[][] = new int[4][4];
            int n= matrix.length;
            int m = matrix[0].length;

              for(int i =0; i<n; i++){
                  for(int  j=0; j<m; j++){
                         matrix[i][j] = sc.nextInt();
                  }
            }

              for(int i=0; i<matrix.length; i++){
                  for(int j=0; j<matrix.length ; j++){
                        System.out.print(matrix[i][j] +" ");
                  }
                  System.out.println();
            }
            System.out.println(minelement1(matrix));
              
      }
}
