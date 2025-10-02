import java.util.Scanner;

public class BinarySearch {

      public static int Binarysearch(int arr[], int key ){

            int start =0;
            int end = arr.length -1;
            

            while (start<=end) {

                  int mid = (start + end)/2;
                  if(arr[mid]== key){
                        return mid;
                  }

                  if(arr[mid]<key){
                        start = mid+1;
                  }

                  if(arr[mid]>key){
                        end = mid-1;
                  }
                  
            }

            return -1;
      }
      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int arr[] = {2,4,6,10,18 ,20 ,30};
            int key = 18;

            int index = Binarysearch(arr, key);

            if(index == -1){
                  System.out.println("There is no element found in the array");
            }

            else{
                  System.out.println("The element is found in the arry At Index : " +index);
            }
       }

}
