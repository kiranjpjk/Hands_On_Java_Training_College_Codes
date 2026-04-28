// Create a class hierarchy Shape → Polygon → Triangle.
// Override area() at each level. Demonstrate multilevel inheritance.
class Shape{
    public void area(){
        System.out.println("Area of a Shape");
    }
}
class Polygon extends Shape{
    @Override
    public void area(){
        System.out.println("Area of a polygon depends on its sides.");
    }
}
class Traingle extends Polygon{
    @Override
    public void area(){
        System.out.println("Area of a Triangle = 1/2 (base * height)");
    }
}

public class Inherit_Poly_3 {
    public static void main(String[] args) {
        Shape obj = new Shape();
        Polygon onj1 = new Polygon();
        Traingle obj2 = new Traingle();
        obj.area();
        onj1.area();
        obj2.area();

    }

}
