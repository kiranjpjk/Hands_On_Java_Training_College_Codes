//"Write a Java program that accepts n integers from the user and stores them in an array.
// Finds and prints the second-largest number without sorting the array.
// Handle cases where all numbers are equal."

import java.util.*;

public class Arr_Oops_2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                second_largest = largest;
                largest = num;
            } else if (num > second_largest && num != largest) {
                second_largest = num;
            }
        }
        if(second_largest == Integer.MIN_VALUE){
            System.out.println("All Integers are equal");
        } else{
            System.out.println("Second larget number is "+ second_largest);
        }
    }
}
