package com.getclass;

public class GetClassDemo {


    public static void main(String[] args) {

        Student s1 = new Student(101, "Sakshi");

        // getClass() returns the runtime class of the object
        System.out.println("Class Name: " + s1.getClass());

        // getName() returns only the class name
        System.out.println("Class Name: " + s1.getClass().getName());

        // getSimpleName() returns simple class name
        System.out.println("Simple Class Name: " + s1.getClass().getSimpleName());
    }
}
