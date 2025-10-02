import java.util.Scanner;

public class arrayinput {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int marks[] = new int [60];

      marks[0] = sc.nextInt();
      marks[1]= sc.nextInt();
      marks[2]= sc.nextInt();

      System.out.println("maths " +marks[0]);
      System.out.println("Physics " +marks[1]);
      System.out.println("Chemistry " +marks[2]);


System.out.println("Length of the " +marks.length);
  


   }   
}
