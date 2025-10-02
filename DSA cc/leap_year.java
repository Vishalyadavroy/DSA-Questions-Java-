import java.util.*;
public class leap_year {
      public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the years :");
            int year = sc.nextInt();
            int n = sc.nextInt();

             String type = (((year%400==0 && year%100==0) || year%4==0)?"Leap-year":"Not a leap-Year");
            String type1 = (n%2==0? "odd" : "Even");
            System.out.println(type);
            System.out.println(type1);

      }
}
