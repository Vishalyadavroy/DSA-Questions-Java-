public class trasposeofmatrix {
      
//  public static void transposematrix(int matrix[][]){
//     int tranpose[][] = new int[matrix[0].length][matrix.length];

//       for(int i =0; i<matrix.length; i++){
//             for(int j =0; j<matrix[0].length ; j++){
//                     tranpose[j][i] = matrix[i][j];
//             }
            
//       }
//        for(int i =0; i<tranpose.length; i++){
//             for(int j =0; j<tranpose[0].length ; j++){
//                   System.out.print(tranpose[i][j] +" ");
//             }
//             System.out.println();
//       }
   
//  }     




/// optimised code for the transpose matrix

 public static void transposematrix(int matrix[][]){
          

      for(int i =0; i<matrix.length; i++){
            for(int j =i+1; j<matrix[0].length ; j++){
                   // swao the element 
                   int temp = matrix[i][j];
                   matrix[i][j] = matrix[j][i];
                   matrix[j][i] = temp;
            }
            
      }
       for(int i =0; i<matrix.length; i++){
            for(int j =0; j<matrix[0].length ; j++){
                  System.out.print(matrix[i][j] +" ");
            }
            System.out.println();
      }
   
 }  
 

      public static void main(String[] args) {
            int matrix[][] = {{1 ,2 ,3},
                              {4 ,5 ,6} ,
                              {7 ,8,9}      };
                              transposematrix(matrix);
      }
}
