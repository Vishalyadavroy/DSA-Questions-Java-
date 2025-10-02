import java.util.*;
public class break_statement {
      public static void main(String arg[]){
           Scanner sc = new Scanner(System.in);
            do{
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        if(n%10==0){
            break;
        }

        System.out.println(n);
            }while(true);
      }
}
