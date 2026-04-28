import java.util.Scanner;

public class Javabasics3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n >= 1 && n <= 7){
            String name;
            switch (n){
                case (1) :
                    name = "Sunday";
                    break;

                case (2) :
                    name = "Monday";
                    break;

                case (3) :
                    name = "Tuesday";
                    break;

                case (4) :
                    name = "Wednesday";
                    break;

                case (5) :
                    name = "Thursday";
                    break;

                case (6) :
                    name = "Friday";
                    break;

                case (7) :
                    name = "Saturday";
                    break;

                default :
                    name = "Unknown";
                    break;
            }
            System.out.println(n + " is a " + name);
        }else{
            System.out.println("Invalid number");
        }

    }
}
//Write a Java program that accepts a day number (1–7) from the user.
//Prints the corresponding day name using a switch statement.
