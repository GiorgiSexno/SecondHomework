package org.example;

public class ChildOfInterfaces implements Interface1, Interface2, Interface3 {
    @Override
    public void printName() {
        System.out.println("Giorgi");
    }

    @Override
    public void printLastName() {
        System.out.println("Sekhniashvili");
    }

    @Override
    public void printAge() {
        System.out.println(30 + " წლის");
    }

    @Override
    public void printCourseName() {
        System.out.println("ავტომატიზაცია");
    }
}
