public class clear_last_ith_bit{



      public static int clear_last_ith_bi(int n  , int i){
            int bitmaks = (~0)<< i;
            return n & bitmaks;
      }
      public static void main(String[] args) {
            System.out.println(clear_last_ith_bi(15, 2));
      }
}