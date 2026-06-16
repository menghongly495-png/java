package Switchcase1;

public class forloop {
    //Loop or interation is a programing struture where you want a block of code to run in repeatation number time.

    //in java there are 4 type of Loop
    //1 - For Loop - when we know fix num iteration execute
    //2 - While Loop - When we do not know fix num of iteration
    //3 - Do while Loop - same with while loop but different syntax
    //4 - Foreach Loop - use for iteration thru array

    public static void main(String[] args) {
        // 1 - for loop - to run repeat  String output 100time

        for( int i = 1; i <=100 ; i++ )//for i in range(100)
            {
            System.out.println(i + "Welcome to mobile legend");
        }

        //revers for loop 
        for( int i = 100; i >=1 ; i-- )//for i in range(100)
            {
            System.out.println(i + "Welcome to mobile legend");
        }
        
    }
}

