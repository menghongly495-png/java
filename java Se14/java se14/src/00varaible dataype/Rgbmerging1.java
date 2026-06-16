public class Rgbmerging1 {
    public static void main(String[] args) {


    //how to declear a string

    String palindrome = "Dot saw I was Tod.";

    //1 Counting string character
    int countPalindromeString = palindrome.length();//output:18

    //2 String concationation

    String startString = "Pa;indrome";
    String stringConcatination = startString + ": " + palindrome;
    System.out.println(stringConcatination);

    //3String methods for UpperCase LowerCase capitalize
    String strToUpperCase = palindrome.toUpperCase(); //out put
    //Out put DOT SAW I WAS TOD
    System.out.println(strToUpperCase);

    String strToLowerCase = palindrome.toLowerCase();

    String strInput = "string"; //==>String

    String capString = strInput.substring(0, 1).toUpperCase() + strInput.substring(1);
    System.out.println(capString); // Outputs: "String"
    //4 String methode for startwith() endwith()

    //5 string formatting

    //6 string sptting(using regular epression)

    //7 String Matching(regular Expression)
    String rule = "Dog | cat |rabbit";
    String sentence1= " Dog";
    System.out.println(sentence1.matches(rule));
    String.sentence2 = "dog";
    System.out.println(sentence1.matches(rule));
    //7.1 string match for a sentence
    
}
}