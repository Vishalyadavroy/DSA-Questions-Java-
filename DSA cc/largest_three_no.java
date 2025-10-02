import java.util.*;
public class largest_three_no {
      public static void main(String arg[]){
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            if(a>b && a>c){
                  System.out.println("Greatest: "+a);
            }
            else if(b>c){
                  System.out.println("Greatest: "+b);
            }
            else{
                  System.out.println("This is the highest number among them "+c);
            }

      }
}
