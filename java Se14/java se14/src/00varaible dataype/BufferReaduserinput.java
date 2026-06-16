
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;



public class BufferReaduserinput {

    public static void main(String[] args)throws IOException{

        //Init bufferreader Oject
        BufferedReader buffereReader = new BufferedReader(new InputStreamReader(System.in));

        //promt name
        System.out.println("Enter your name:");

        //where we read the user input
        String paragrah = buffereReader.readLine();

        //Print out Buffer Input 

        System.out.println(paragrah);



    }
    
}
