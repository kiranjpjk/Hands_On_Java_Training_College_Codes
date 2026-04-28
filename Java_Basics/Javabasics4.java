import java.util.Scanner;

public class Javabasics4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int palin = n;
        int rev = 0;
        if(n > 0){
            while(palin > 0){
                int temp = palin % 10;
                rev = rev * 10 + temp;
                palin /= 10;
            }
        }
        if(rev == n){
            System.out.println("It is a Palindrome");
        }else{
            System.out.println("It is not a Palindrome");
        }

    }

}
// Write a Java program that accepts an integer from the user.
// Checks if the number is a palindrome (same forward and backward).
// Do not convert the number to a string; use arithmetic operations.
