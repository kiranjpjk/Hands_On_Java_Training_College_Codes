package com.example.models;

//"Create a class Employee with fields name (public), salary (private), and department (protected).
// Demonstrate accessing these fields from:
// Same class
// Subclass in same package
// Subclass in different package"
public class Employee {
    public String name;
    private double salary;
    protected String department;
    public Employee(String name, double salary, String department){
        this.name = name;
        this.salary = salary;
        this.department = department;
        }
    public void showDetails(){
         System.out.println("Name: " + name);
         System.out.println("Salary: " + salary);
         System.out.println("Department: "+ department);
    }
}
