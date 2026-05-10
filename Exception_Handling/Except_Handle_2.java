// Create a program that demonstrates multiple catch blocks
// for different exceptions (ArithmeticException, NullPointerException).
public class Except_Handle_2 {
    public static void main(String[] args) {
        String name = null;
        int i = 0; int j =18;
        try {
            System.out.println(name.length());
            int num = j / i;
        }catch (NullPointerException e){
            System.out.println("Innvalid : " + e);
        }catch (ArithmeticException a){
            System.out.println("Error: " + a);
        }
    }
}
