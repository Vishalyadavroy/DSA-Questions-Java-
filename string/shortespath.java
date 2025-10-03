import java.util.Scanner;

public class shortespath {

      public static float shortespath(String path){
            int x = 0 ;
            int y = 0 ;
      for(int i =0; i<path.length(); i++){
            char dir = path.charAt(i);

            // south
            if(dir == 'S'){
                  y--;
            }

            //north
        else if(dir == 'N'){
            y++;
        }

        else if(dir == 'W'){
            x--;
        }

        else if( dir == 'E'){
            x++;
        }

       
      }
       int x2 = x*x;
        int y2 = y*y;
        
        return (float) Math.sqrt(x2 + y2);

      }
   
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String path = "WNEENESENNN";

     
      System.out.println(shortespath(path));
    } 
    
    
     

}
