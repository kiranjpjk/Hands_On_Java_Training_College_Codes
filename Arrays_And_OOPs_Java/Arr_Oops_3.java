// Write a Java program that defines a class Student with attributes name and rollNumber. 
// Creates an object of Student and prints its details.
class Student{
    String name;
    int rollNumber;
    
    public void show(){
        System.out.println("Student name is " + name + " and RollNumber is  " + rollNumber);
    }
}
public class Arr_Oops_3 {
    public static void main(String[] args) {
        Student obj = new Student();
        obj.name = "Kiran";
        obj.rollNumber = 42614048;
        obj.show();
    }
}
