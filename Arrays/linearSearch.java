import java.util.Scanner;

public class linearSearch {

    public static int linearSearch(int numbers[] , int key ){
       
      for(int i =0 ; i<= numbers.length ; i++){
               
            if(numbers[i] ==  key ){
                return i ;
            }
      }

      return -1;
    }



public static void main(String[] args) {
      int numbers[] = {45, 46 , 50 , 60, 70, 90};
      int key = 60;
            

      int index = linearSearch(numbers, key);
      if(index == -1){
            System.out.println("The element is not found");
      }
      else{
            System.out.println("The element is found at this index " +index);
      }
}
    
}
