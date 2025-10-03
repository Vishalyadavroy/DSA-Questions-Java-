import java.util.Scanner;

public class inputoutputinstring {
      public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the string : ");
            String name  = sc.nextLine();
           
             System.out.print("Enter the string : ");
            String name2 = sc.nextLine();
           
           
            System.out.print(name.length()); // this will print he length of the string 
            System.out.println();
            
            System.out.print(name2.length());
             sc.close();
      }
     
}
