public class stringCompare {
      public static void main(String[] args) {
            String st1 = "Tony";
            String st2 = "Tony";
            String st3 = new String("Tony"); //because of the intering used to check value yaha value check hoti hai 

            if(st1==st2){// this == check only the object level per same hai kya 
                  System.out.println("String ar equal");
            }else{
                  System.out.println("String are not a Equal");
            }


            if(st1==st3){
                  System.out.println("String ar equal");
            }else{
                  System.out.println("String are not a Equal");
            }



            
            if(st1.equals(st3)){ // this is used to compare when be defined the value with the new keywords
                  System.out.println("String ar equal");
            }else{
                  System.out.println("String are not a Equal");
            }
      }
}
