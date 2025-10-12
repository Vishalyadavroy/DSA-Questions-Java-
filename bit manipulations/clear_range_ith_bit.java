public class clear_range_ith_bit{



      public static int clear_last_ith_bi(int n  , int i , int j){
           int a = ((~0)<<(j+1));
           int b = (1<<i)-1;
           int bitmask = a | b;
           return n & bitmask;

      }
      public static void main(String[] args) {
           System.out.println(clear_last_ith_bi(10, 2, 4));
      }
}

/// a/b 
/// pattern absorb kar lo 
/// then and ke sath multiply kar lo 