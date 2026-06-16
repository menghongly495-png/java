package Switchcase1;
//What is an array?
//Array is a collection datatype that hold multiple iteam store within variable name

import java.util.Arrays;

//in java array can be fix size or dinamic size . array are mutable (CRUD). Array can be in  1 Demensional and multi dimensional.

public class ArrayBasic {
    public static void main(String[] args) {
        
        //1. defind an array with fixed size. ex Create a list of four fruit
        String[] fruitArray = new String[4];
        fruitArray =  new String[]{"apple", "Banana", "Durain", "Chery"};

        //1.1 Find(READ)array item
        System.out.println(fruitArray[0]);

        //1.2Edite(update)
        fruitArray[3] = "Kiwi";
        System.out.println(fruitArray.toString());
        //1.3unpack an array
       for(int i = 0; 1<fruitArray.length; i++){
        System.out.println("Index:" + 1 + fruitArray[i]);
       }
       //1.4 how to search(linear search)
       String targetFruit = "Apple";
       Boolean isFound = false;  

       for (int j = 0; j< fruitArray.length; j++){
        if (fruitArray[j]. equals(targetFruit)) {
            isFound = true;
            System.out.println("FOUND! At index" + j);
            break;
        }
       }
    if (!isFound) {
        System.out.println("Not Found!");
        
    }
    //1.5 binary search
    System.out.println();

        //2 define dynamic array
        int[] b14Scores =  new int[]{20, 32 , 47 , 50 , 62 , 78 ,81 , 90 , 97};

        //2.1 find(read) array iteam 
        System.out.println(b14Scores[3]);
        // 2.2 how yo search binary
        int index = Arrays.binarySearch(b14Scores, targetScore);
        if (index>0) {
            System.out.println("Found At index:" + index);
            
        }
        else{
            System.out.println("NOT FOUND!");
        }
                
    }
}
