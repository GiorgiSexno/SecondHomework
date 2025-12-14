package org.example;

public class Main {
    public static void main(String[] args) {
        //  დავალება 1
        Student student1 = new Student();
        student1.name = "გიორგი";
        student1.age = 30;
        student1.courseName = "ავტომატიზაცია";
        student1.printInfo();
        student1.printStudentInfo();
        // დავალება 2
        Cat cat1 = new Cat();
        cat1.makeSound();
        // დავალება 3
        StudentsScoreArray s1 = new StudentsScoreArray();
        s1.studentsScoreMoreThen75();
        // დავალება 4
        ChildOfAbstractClass object1 = new ChildOfAbstractClass();
        object1.setAge(30);
        // დავალება 5
        ChildOfInterfaces object2 = new ChildOfInterfaces();
        object2.printName();
        object2.printLastName();
        object2.printAge();
        object2.printCourseName();
        // დავალება 6
        OverloadClass overLoad = new OverloadClass();
        int [] arrayInt = {18,99,77,66,12,35,87,44};
        String [] arrayString = {"Giorgi","Mariami","Lela","Zura","salome","Levani"};
        overLoad.printArray(arrayInt);
        overLoad.printArray(arrayString);

    }
}
