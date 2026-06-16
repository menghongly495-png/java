public class DataTypeVariable {
    public static void main(String[] args) {


    // 1. Comparison
        int num1 = 5;
        int num2 = 10;
    //Equal compare
    // Equal compare (Fixed: Added parameters and corrected 'println')
        System.out.println(num1 == num2);


    //Less than
        System.out.println(num1 < num2); // true
    //Casting is the process of converting a variable from one data type to another 
    //1 . Implicit Casting (widening): to convert one data type to another thru
    Short num = 1;
    Double doubleValue = 1.1 +num;

    System.out.println(doubleValue);

    //2Explicit Casting (Narrowing)

    String numStrInput = "20";
    //convert Str input from command line scanner class to input.
    Double numDouble = Double.parseDouble(numStrInput);
    Integer numInt2 = Integer.parseInt(numStrInput);
    
    System.out.println(numDouble);-
    System.out.println(numInt2);
    }
}
