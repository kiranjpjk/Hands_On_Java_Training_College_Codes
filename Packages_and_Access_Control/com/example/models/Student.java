package com.example.models;
// Create a class Student with private fields and public getters/setters.
// Show how encapsulation works by restricting direct access.
public class Student {
    private String name;
    private int rollno;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public void showStudentDetails(){
        System.out.println("Student Name: "+ getName());
        System.out.println("Student RollNo: "+ getRollno());
    }
}
