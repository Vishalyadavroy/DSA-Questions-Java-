import java.util.Scanner;

public class findingCharacter {
      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String str = "I am here for you";
            System.out.println(str.charAt(5));

            for(int i =0; i<str.length(); i++){
                  System.out.print( i + "->" +str.charAt(i) +" "); // This will print with index
                  
                  
            }
      }
      
}
