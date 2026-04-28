import java.util.*;
public class Javabasics2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n > 0 && n % 2 == 0){
            System.out.println(" It is positive and even , so the square number is " + n * n);
        } else if (n > 0 && n % 2 != 0) {
            System.out.println(" It is positive and odd , so the cube number is " + n * n * n);
        }else if(n == 0) {
            System.out.println("Input is zero");
        }else{
            System.out.println("Input is negative");
        }
    }
}
//Write a Java program takes an integer input from the user:
//If positive and even print the square of the number.
//If positive and odd print the cube of the number.
//If negative print that ""input is negative""."
