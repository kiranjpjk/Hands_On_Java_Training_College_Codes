// Create a program that reads an integer from the user.
// Handle InputMismatchException if the user enters a non-integer value.

import java.util.Scanner;

public class Except_Handle_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int num = sc.nextInt();
            System.out.println("You entered num is " + num);
        } catch (Exception e) {
            System.out.println("Error: please enter a valid number");
        }finally {
            sc.close();
        }
    }
}