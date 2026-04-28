// Create a base class Employee with a method getRole() Create subclasses Manager and Developer that override getRole().
// Write a program to store different objects in an array of Employee and call getRole() for each.

class Employee{
    public String getRole(){
        return  "Employee do a work";
    }
}
class Manager extends Employee{
    @Override
    public String getRole(){
        return "Manager check the empolyee";
    }
}
class Developer extends Employee{
    @Override
    public String getRole(){
        return "Developer works with employee";
    }
}
public class Inherit_Poly_1 {
    public static void main(String[] args) {
        Employee[] obj = {
                new Employee(), new Manager(), new Developer()
        };
        for(Employee emp : obj){
            System.out.println(emp.getRole());
        }
        
    }
}