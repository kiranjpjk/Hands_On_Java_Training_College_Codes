// Create two packages: com.example.math and com.example.app.
// In math, create a class Calculator with add() and subtract() methods.
// Use these methods in app package.
//
// Create a package com.example.utils with a class StringHelper
// that has a method reverseString().
// Demonstrate importing and using it in another class.
package com.example.app;


import com.example.models.Employee;
import com.example.models.Manager;
import com.example.models.Student;
import com.example.utils.StringHelper;
import com.example.math.Calculator;


public class App {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        int num1 = obj.add(5,5);
        int num2 = obj.subtract(5,2);
        System.out.println("ADD: " + num1);
        System.out.println("SUBTRACT: "+ num2);
        System.out.println();

        StringHelper obj1 = new StringHelper();
        String Original = " Kiran";
        String reversed = obj1.ReverseString(Original);
        System.out.println("Original String is " + Original);
        System.out.println("Reversed String is " + reversed);
        System.out.println();

        Employee emp = new Employee("Kiran",50000,"IT");
        emp.showDetails();

        Manager manager = new Manager("SAi",80000, "HR");
        manager.showManagerDetails();

        Developer developer = new Developer("Venkat", 90000, "DEVELOPMENT");
        developer.showDeveloperDetails();

        System.out.println();

        Student obj3 = new Student();
        obj3.setName("Kiran");
        obj3.setRollno(58);
        obj3.showStudentDetails();
        obj3.setName("Venkat");
        obj3.setRollno(95);
        obj3.showStudentDetails();

    }
}
