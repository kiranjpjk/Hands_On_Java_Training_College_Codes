// Write a Java program that creates an integer array of size 5.
// Accepts values from the user.
// Calculates and prints the sum and average of the array elements.

import java.util.Scanner;

public class Arr_Oops_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        int avg = 0;
        for(int ar : arr){
            sum += ar;
        }
        avg = sum / 2;

        System.out.println("Sum : " + sum);
        System.out.println("Average : " + avg);
    }
}