package com.example.app;

import com.example.models.Employee;

public class Developer extends Employee {
    public Developer(String name, double salary, String department){
        super(name, salary, department);
    }
    public void showDeveloperDetails(){
        System.out.println("Name: " + name);
//        System.out.println("Salary: " + salary);
        System.out.println("Department: "+ department);
    }
}
