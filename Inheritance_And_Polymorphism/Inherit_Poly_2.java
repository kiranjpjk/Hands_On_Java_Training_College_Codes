//Create a class Printer with overloaded print() methods.
// Create a subclass ColorPrinter that overrides one of the print() methods.
// Demonstrate both overloading and overriding in the same program.

class Printer{
    public void print(){
        System.out.println("Normal Print ");
    }
    public void print(String name){
        System.out.println("Print the Name : "+ name);
    }
    public void print(int nu){
        System.out.println("Print the No: "+ nu);
    }
}
class ColorPrinter extends Printer{
    @Override
    public void print(int no) {
        System.out.println("Color Print from the Color Print");
    }
}
public class Inherit_Poly_2 {
    public static void main(String[] args) {
        Printer obj1 = new Printer();
        ColorPrinter obj2 = new ColorPrinter();
        obj2.print(5);
    }
}
