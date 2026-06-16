//to import library Apache command lang3 for handling
//import org.apache.commons.lang3.StringUtils;
//public class commandlang3 {

   // public static void main(String[] args) {
    //    String palindrome = "Dot saw I was Tod.";
    //    String capString = StringUtils.capitalize(palindrome);
     //   System.out.println(capString);
       // System.out.println(palindrome.toUpperCase());
//}
//}
public class commandlang3 {
    public static void main(String[] args) {
        String palindrome = "dot saw I was Tod."; // changed 'D' to 'd' to test capitalization
        
        // Pure Java alternative to StringUtils.capitalize()
        String capString = palindrome.substring(0, 1).toUpperCase() + palindrome.substring(1);
        
        System.out.println(capString); // Outputs: Dot saw I was Tod.
        System.out.println(palindrome.toUpperCase());
    }
}