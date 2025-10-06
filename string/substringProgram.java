public class substringProgram {

public static String substring(String str , int si , int ei){
                 String subString = "";
                 for(int i =si ; i<ei ; i++){
                  subString += str.charAt(i);
                 }

                 return subString;
}

      public static void main(String[] args) {
            String str = "Hello World";
            //      System.out.println(substring(str, 0, 5));
                  System.out.println(str.substring( 0,5)); // inbuild functions 
      }
}
