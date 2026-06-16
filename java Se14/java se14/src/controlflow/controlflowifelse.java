package controlflow;

import java.net.SocketTimeoutException;

public class controlflowifelse {
    private static Integer myAge = 23;

    public static void main(String[] args) {
        //write condition to check if the  user is eligible to vote

        if (myAge >=18){
            System.out.println("You are eligible to vote");
        }
        else if (myAge < 18){
            System.out.println("You are not eligible to vote");
        }

    }
}
