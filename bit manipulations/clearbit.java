
public class clearbit {

    public static int clearItnbit1(int n  , int i ){
      int bitMask = ~(1<<i);
      return n & bitMask;
    }

      public static void main(String[] args) {
            System.out.println(clearItnbit1(10, 1));
      }
}
