public class updateithbit {


      public static int clearIthbit(int n , int i ){
            int bitmask = ~(1<<i);
            return n & bitmask;
      }


   public static int setIntBit(int n ,int i){
             int  bitMask = 1 << i;
            return n | bitMask;


      }


      public static int upadateIthbit(int n , int i , int newBit){
            if(newBit==0){
                  return clearIthbit(n, i);
            }else{
                  return setIntBit(n, i);
            }
      }
      public static void main(String[] args) {
        System.out.println(upadateIthbit(10, 2, 1));
      }
}
