package org.example;

public class ChildOfAbstractClass extends AbstractClass {
    public String name;
    double salary;
    private int age;

    public void setAge(int age){
        this.age = age;
    }

    @Override
    public void printMyAge() {
        System.out.println(30);
    }
    @Override
    public void printCity() {
        System.out.println("Tbilisi");
    }
}
