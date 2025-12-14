package org.example;

public class OverloadClass {
    void printArray(int[] arrayInt){
       for (int i = 0; i < arrayInt.length; i++){
           System.out.println(arrayInt[i]);
       }
   }
    void printArray(String [] arrayString){
       for (int i = 0; i < arrayString.length; i++){
           System.out.println(arrayString[i]);
       }
   }
}
