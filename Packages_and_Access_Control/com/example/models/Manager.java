package com.example.models;

public class Manager extends Employee {
    public Manager(String name, double salary, String department){
        super(name,salary, department);
    }

    public void showManagerDetails(){
        System.out.println("Name: " + name);
//        System.out.println("Salary: " + salary);
        System.out.println("Department: "+ department);
    }
}
