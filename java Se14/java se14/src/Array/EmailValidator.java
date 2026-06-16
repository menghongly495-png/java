
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidator {
    public static void main(String[] args) {
        // REGEX BREAKDOWN:
        // ^(?=.*[0-9])(?=.*[a-zA-Z])[a-zA-Z0-9._-]+ -> Before @: letters/numbers/dots, must have >=1 digit & >=1 letter
        // @[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$          -> After @: valid domain structure
        String regex = "^(?=.*[0-9])(?=.*[a-zA-Z])[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        Pattern emailPattern = Pattern.compile(regex);

        // 1. Text before @ symbol
        // 2. Text after @ symbol
        // 3. Must contain at least a number
        // 4. Has both text and number digit
        // Example: menghongly459pornhub@gmail.com

        System.out.println("Welcome to our App, Please Login");
        System.out.print("Email: "); // Using print instead of println keeps the input on the same line

        Scanner scanner = new Scanner(System.in);
        String emailInput = scanner.nextLine(); // Fixed capital 'L'

        Matcher match = emailPattern.matcher(emailInput);
        boolean isEmailValid = match.matches(); // Changed to matches() for full string validation

        if (isEmailValid) {
            System.out.println("The email input valid");
        } else {
            System.out.println("The email input is not valid");
        }

        // Cleaned up the debugging prints at the end
        System.out.println("Result: " + emailInput + " -> " + isEmailValid);
        
        scanner.close(); // Good practice to close the scanner
    }
}

