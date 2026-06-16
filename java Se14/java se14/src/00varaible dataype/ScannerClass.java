import java.util.Scanner;

public class ScannerClass {
    //main fuction

    public static void main(String[] arge) throws Exception{
        // In java there are 2 way you can user inout information from command Line 
          //- java Scanner class,
          // - Java buffer class
        
        // - read user Data Java scanner class, thru scanner clss yoou can read  and parse(convert) from String 
        // to string , int and double(, point)
        //Initieze scanner
        Scanner scanUserInput = new Scanner(System.in);

        //Promt for name

        System.out.println("Enter your name:");
        // Java wait to read user input date using nextline()
        // for read string and store in name variable
        String name = scanUserInput.nextLine();
        //promt for number int or short
        System.out.println("Enter you age:");
        //scanner for the age input  Short
        Short age = scanUserInput.nextShort();
        //
        
        //Integer age = scanUserInput.nextInt();

        //output name in CLI
        System.out.println("Hello, my name is "+ name + "I am" + age + "years old");
        
        
    }
    
}
