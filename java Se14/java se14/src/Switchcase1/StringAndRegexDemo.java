package Switchcase1;

import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class StringAndRegexDemo {
 public static void main(String[] args) {
 // a) Demonstrate FOUR String methods
 String sample = " Java Programming is fun! ";
 System.out.println("Original: '" + sample + "'");
 System.out.println("Length: " + sample.length());
 System.out.println("Uppercase: " + sample.toUpperCase());
 System.out.println("Starts with ' Java': " + sample.startsWith(" Java"));
 System.out.println("Substring (2, 6): '" + sample.substring(2, 6) + "'\n");
 // b) Create a Pattern to validate an email address
 // Regex explanation in comment below
 String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
 Pattern pattern = Pattern.compile(emailRegex);
 Scanner scanner = new Scanner(System.in);
 System.out.print("Enter an email address to validate: ");
 String inputEmail = scanner.nextLine();
 // c) Read input and print whether it is valid or not
 Matcher matcher = pattern.matcher(inputEmail);
 if (matcher.matches()) {
 System.out.println("Result: Valid email address.");
 } else {
 System.out.println("Result: Invalid email address.");
 }

 scanner.close();
 }
}
