import java.util.*;
public class lossy_con {  
      public static void main(String args[]){
          Scanner sc = new Scanner(System.in);
          float a = 25.5f;
        //  int b = a;  // this will show error becuse jave does not allowed the lossy conversion 
          
           int b = (int) a;
           System.out.println(b);

           char ch = 'a';
           char ch1 = 'b';
           int number = ch;
           int number1 = ch1;
      System.out.println(number);
      System.out.println(number1);
      }
}
