// Create a custom exception PasswordTooWeakException.
// Throw it if the password length is less than 8 characters.

import java.util.Scanner;
class PasswordTooWeakException extends Exception{
    public PasswordTooWeakException(String name){
        super(name);
    }
}

class Except_handle_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = sc.nextLine();
        try{
            if(password.length() < 8){
                throw new PasswordTooWeakException("Invalid Password : Your password is must be greater than 8 characters.");
            }
        } catch (PasswordTooWeakException e){
            System.out.println(e);
        }
    }
}
