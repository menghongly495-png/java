import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;



public class Redex1 {
    public static void main(String[] args) {

        //create pattern to look for any word mention in paragrah
         Pattern petPattern = Pattern.compile("cat|dog|cat|Dog|CAR|DOG");


         System.out.println("Write a sentence related to pet:");
         Scanner readInput = new Scanner(System.in);
         String useStory= readInput.nextLine();


         //Matcher
         Matcher userStoryMatcher = petPattern.matcher(useStory);

         boolean isMatched = userStoryMatcher.find();

         System.out.println(isMatched);//output: true / false
    }


}
