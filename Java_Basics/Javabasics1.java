import java.util.*;
public class Javabasics1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        double n2 = sc.nextDouble();
        char n3 = sc.next().charAt(0);
        boolean n4 = sc.nextBoolean();
        float n5 = sc.nextFloat();

        System.out.println(n1 + " is int");
        System.out.println(n2 + " is double");
        System.out.println(n3 + " is char");
        System.out.println(n4 + " is boolean");
        System.out.println(n5 + " is float");
    }
}
//Write a Java program that declares variables of all primitive data types (int, double, char, boolean). 
//Assigns values and prints them in a single line using System.out.println().
