package Switchcase1;
import java.util.Scanner;

public class pratice {
    public static void main(String[] args) {

        Scanner scannerInput = new Scanner(System.in);
        System.out.println("enter you  enteger: ");
        Integer numInput = scannerInput.nextInt();
        
        if (numInput % 3 == 1) {
            System.out.println("num Input is Fizz");
            
        }
        else if (numInput % 5 == 1){
            System.out.println("num Input is Buzz");
        }
        else if (numInput % 3 == 1 && numInput % 5 ==1 ){
          System.out.println("num Input is fizz and buzz");
        }
        scannerInput.close();

    }
}
