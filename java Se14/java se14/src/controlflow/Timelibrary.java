package controlflow;
//lib to read local HW time and date
import java.time.LocalTime;

public class Timelibrary {

    public static void main(String[] args) {
        //1 to get Local time
        int timeNow = LocalTime.now().getHour();

        if(timeNow>=13){
            System.out.println("Good afternoon");
        }
        else if(timeNow >=18){
            System.out.println("Good evenning");

            }
        else if (timeNow>=21 && timeNow<=23){
            System.out.println("good Night");
        }
        else if (timeNow > 23){
            System.out.println("Good morning");
        }
        
    }
    
}
