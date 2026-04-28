// Write a Java program that defines a class Rectangle with attributes length and width.
// Uses a constructor to initialize these values. Adds a method calculateArea() to return the area.
// Demonstrates the class by creating an object and printing the area.

class Rectangle{
    int length;
    int width;
    public Rectangle(int length,int width){
        this.length = length;
        this.width = width;
    }

    public int calculateArea(){
        int area;
        return  area = length * width;
    }

}
public class Arr_Oops_4 {
    public static void main(String[] args) {
        Rectangle obj = new Rectangle(5,5);
        System.out.println("Area of Rectangle is " + obj.calculateArea());
    }

}
