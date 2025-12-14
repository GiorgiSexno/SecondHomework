package org.example;

public class Student extends Person{
     String courseName;
     void printStudentInfo(){
        System.out.println("ჩემი სახელია " + name + ", ჩემი ასაკია " + age + ", ჩემი კურსის სახელია " + courseName);
    }
}
