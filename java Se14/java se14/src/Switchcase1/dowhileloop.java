package Switchcase1;
import java.util.Scanner;

public class dowhileloop {
    public static void main(String[] args) {
        String inputString = "";
        Scanner scanInput = new Scanner(System.in);

        do{
            System.out.println("Enter a string");
            inputString = scanInput.nextLine();
        }
        while(!inputString.equals("Quit"));

        scanInput.close(); 
    }
    
    
}
