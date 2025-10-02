import java.util.*;
public class income_tax_cal {
      public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            int income = sc.nextInt();
            if(income<=5L){
              System.out.println("Tax on income is  0%" +income*0 +"%");
            }
            else if(income>5l && income<=10l){
                 System.out.println("Tax on income is  20%" +income*0.20 +"%");
            }

            else{
                  System.out.println("Tax on income is  30%" +income*0.30 +"%");
            }
      }
      
}
