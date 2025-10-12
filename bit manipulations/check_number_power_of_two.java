public class check_number_power_of_two{

      public static boolean ispoweroftwo(int n ){
            return (n&(n-1)) == 0;
      }
      public static void main(String[] args) {
            System.out.println(ispoweroftwo(15));
      }
}