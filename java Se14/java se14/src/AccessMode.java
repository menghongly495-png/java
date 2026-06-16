public class AccessMode {
    //Access Modifier .aka Access Mode is the Access rule applied to Variable and Function/Method within Java programming file and Package.
//NOTE - Data ==> Variable and Function, File == Class
// Public -- any file & package can access your data.
// Private -- the data can only access within its file.
// Default -- the data can access with its Package
// Protected -- the data can be access within the File and subclasses.

class Animal {
    //This data Varibale can access public thru out File, SubClasses and Package
    public static String className = "Animal";

    public static void greetingFromAnimal(){
        System.out.println("Greeting from Animal class's function");
    }

    //Create Private variable and function demo by yourself

    //Defualt -- data Variable and Function
    static String typeAnimal = "Malmal";

    static void showType() {
        System.out.println("Animal type : "+typeAnimal);
    }

    //Proected -- data can access within its Subclasses and packages
    protected static int age = 12;

    protected static void showAge() {
        System.out.println("Age: "+age);
    }
}
class Dog extends Animal {
    public static void main(String[] args) {

        //Access variable from Class: Animal
        System.out.println(className);

        System.out.println("Default access mode" + typeAnimal);

        System.out.println("Protected Access mode: age="+ age);

        //Access greetingFromAnimal() from animal Class
        greetingFromAnimal();
    }
}

public class AccessMod extends Animal {
   
    public static void main(String[] args) {
        //Access variable from Class: Animal
        System.out.println(className);
    }
}




}
