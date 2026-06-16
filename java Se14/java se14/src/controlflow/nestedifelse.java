package controlflow;
import java.util.Scanner;

public class nestedifelse {
    public static void main(String[] args) {
        Scanner scannerInput = new Scanner(System.in);
        //Promt for use to type in integer
        System.out.println("Enter you enteger:");
        Integer numInput = scannerInput.nextInt();// next line() for read str

        System.out.println(numInput);
        if(numInput >= 0){
            if (numInput != 0) {
                System.out.println("the number is positive!");

           
                
            }
            else {
                System.out.println("the number is zero");
            }
        }
        else{
            System.out.println("the number is negative!");
        }
       
        
    }
    
}
