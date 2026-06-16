import java.util.regex.Pattern;
import java.util.Scanner;
import java.util.regex.Matcher;


public class Redex2 {
    
    public static void main(String[] args) {
        //create regular expression pattern

       Pattern emailPattern = Pattern.compile("^[a-z0-9.-.-]+@+[a-z.-_]+\\.[a-z]{2,}$");
       //i.e menghongly495pornhub@gmail.com
//1 text before@ symbol
//2 text after@symbol
//3 Must contain aleast has number
//4 has both text and number degit
       //Password rule:
       //1 Aleast 8 or above text
       //2 aleast special symbol
       //3Contain atleast one degit
       System.out.println("Welcome to our App,Please Login");
       System.out.println("Email:");

       Scanner scanner = new Scanner(System.in);
       String emailInput = scanner.nextLine();

       Matcher match = emailPattern.matcher(emailInput);
       boolean isEmailValid = match.find();
       if(isEmailValid){
        System.out.println("The email input valid");
       }
       else{
        System.out.println("The email input is not valid");
       }
       System.out.println(emailInput + isEmailValid);
       System.out.println("emailInput");
    }
}
