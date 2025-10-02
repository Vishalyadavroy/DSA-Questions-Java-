import java.util.*;
public class add_item_gst {
      public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            float pencil = sc.nextInt();
            float pen = sc.nextFloat();
            float eraser = sc.nextFloat();
          
            float sum = pencil + pen +eraser;
            System.out.println("Total bill :" +sum);
      

            // bill with the 18% gst 
            float new_bill = sum + (0.18f *sum);
            System.out.println("Total bill with gst :" +new_bill);
      }
      
}
