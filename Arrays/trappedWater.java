public class trappedWater{

 public static int trappwater(int height[]){
      int n = height.length;
       //calculate leftmax boundary of the array 
       int leftmax[] = new int[n];
       leftmax[0] = height[0];
       for(int i=1 ; i<n ; i++){
            leftmax[i] = Math.max(leftmax[i-1], height[i]);
       }
       // calculate rightmax boundary of the array

       int rightmax[] = new int[n];
       rightmax[n-1] = height[n-1];
       for(int i = n-2 ; i>=0 ;i--){
            rightmax[i] = Math.max( height[i],rightmax[i+1]);
       }

       int trappedWater = 0;
       //loop
       for(int i=0 ; i<n ; i++){
             // find the waterlevel =min(leftmax[i] ,rightmax[i])
           int  waterlevel = Math.min(leftmax[i] , rightmax[i]);
            // calculate the taraped water = waterlevel - height[i] 
          trappedWater = trappedWater + waterlevel - height[i];

       }

   return trappedWater;
 }


  public static void main(String[] args) {
      int height[]= {4 ,2 ,0,6,3,2,5};
      System.out.println(trappwater(height));
  }
}