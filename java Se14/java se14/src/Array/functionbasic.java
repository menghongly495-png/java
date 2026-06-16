public class functionbasic {
    //Declear variable for Internal class only
    private static String name = "Rith";
    //Public: any External class / file in java can access your content(function , variable)
    //private: no external class / file can access your content ( function , viriable)
    //Static : means var, fucntionare belong to its created Internal class
    public static void main(String[] args) {
        //fucntion usage/ invork a function
        int result = Addition(4,7);
        System.out.println(result);
    }
    //fucntion or methode is a blog of code where you develop it to perform a spicific task 
    //create a function
    private static String Greeting (String guestname){
        return"welcome"+guestname+"to kirirom ticnology";
    }
    //create a function
    private static Integer Addition(int a , int b){
        int answer; // Integer answer2
        answer = a + b;
        return answer;
    }

()