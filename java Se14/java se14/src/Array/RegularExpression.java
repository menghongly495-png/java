import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;


public class RegularExpression {
    
        public static void main(String[] args) {
        //Defenitioon
        //regular expressionRegex) is set of expression charectors that is use to identify a string partern and matching

        //To use regular expession in java , you need to user pattern and matching Object


        //Pattern : set  what you are searching for.
        //Matcher : take the actual input compare if match with pattern 
        //to set passcode:
        //create passcode pattern :1234
        //to login your iphone you must Input (Matching):1234

        //i.e Email:Menghongly@gmail.com[]
        Pattern passcode = Pattern.compile("12345");
        //promt for  Enter passcode from user using Scanner class
        System.out.println("Enter passcode: ");
        Scanner readInput = new Scanner(System.in);
        String userInputPasscode = readInput.nextLine();
        
        
        //When user input passcode  to the app we check if it ;ike our set pattern or not
        Matcher passcodeInput = passcode.matcher(userInputPasscode);
        //to get true / false answer frm pattern Matching 
        boolean isPasscodeCorrect = passcodeInput.find();
        System.out.println(passcodeInput);
        System.out.println(isPasscodeCorrect);//True|false

       


    }
    
}
