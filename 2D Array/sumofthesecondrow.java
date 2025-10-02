public class sumofthesecondrow {


      public static void sumofsecondrow(int array[][]){
            int sum = 0;
            // int row =2;
            for(int i =0; i<array[0].length ; i++){
                  sum += array[2][i];
            }
                  
            System.out.println(sum);
      }
      public static void main(String[] args) {
            int array[][] = {{1 , 4, 9},
                              {11 ,4,3},
                              {2, 2, 3}
        };
        sumofsecondrow(array);
      }
}
