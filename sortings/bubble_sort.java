public class bubble_sort {

  public static void bubblesort1(int arr[]){
      for(int turn = 0; turn<arr.length-1 ; turn++){
            int swapcount=0;
            for(int j=0; j<arr.length-1-turn; j++){
                  if(arr[j]>arr[j+1]){
                  int temp = arr[j];
                  arr[j] =arr[j+1];
                  arr[j+1] = temp;
             swapcount++;

                  }
                  if(swapcount==0){
                        break;
                  }
                 
            }
            
   System.out.println(swapcount);
      }
      
  }


  public static void printarray(int arr[]){
      for(int i =0; i<arr.length ;i++){
            System.out.print(arr[i] +" ");
      }
      System.out.println();
  }
      public static void main(String[] args) {
            int arr[] = {1,2,3,4,5};

            bubblesort1(arr);
            printarray(arr);
      }
}
