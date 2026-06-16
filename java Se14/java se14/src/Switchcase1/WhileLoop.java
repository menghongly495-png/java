package Switchcase1;
import java.util.Scanner;

public class WhileLoop {
    //2- while Loop 
    public static void main(String[] args) {
        //int j = 1;

        //while (j<=100) {
         //   System.out.println(j + "welcome mobile legend");
          //  j++;
        //}
        String inputString= "";
        Scanner scanInput = new Scanner(System.in); 
        while (!inputString.equals("Quit")){
             System.out.println("Write somthing or [type 'Quit' to end program]:");
             
             inputString = scanInput.nextLine();

             System.out.println("Printed" + inputString);
        

        }

        while (true) {
            System.out.println("Write some string or [Type 'Quit' to end program]:");
            inputString = scanInput.next();

            if (inputString.equals("Quit")){
                break;
//different
            }
            else if (inputString.equals("Pass")){
                continue;

            }
        

            
        }
        scanInput.close(); 

    }
}
