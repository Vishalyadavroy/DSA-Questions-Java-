public class selection_sort {


      public static void selection_sort1(int arr[]){
             for(int i = 0 ;i<arr.length-1;i++){
                       int minPost=i;
                       for( int j=i+1 ; j<arr.length ; j++){
                          if(arr[minPost] >arr[j]){
                              minPost =j;
                          }
                       }

                       int temp = arr[minPost];
                       arr[minPost] =arr[i];
                       arr[i] = temp;
             }



      }
   public static void printArray(int arr[]) {
      for(int i =0 ; i<arr.length ; i++){
            System.out.print(arr[i] +" ");
      }
      System.out.println();
      
   }




      public static void main(String[] args) {
            int arr[] = {5,4,1,3,2};
            selection_sort1(arr);
            printArray(arr);
      }
}
