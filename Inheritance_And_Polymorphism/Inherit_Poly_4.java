// Create a class Appliance with turnOn(). Override in Fan and Light.
// Demonstrate polymorphism using references of type Appliance.


class Appliance{
    public void turnOn(){
        System.out.println("Appliance are turned on");
    }
}
class Fan extends Appliance{
    @Override
    public void turnOn(){
        System.out.println("Fan is Turned on and it is spinning");
    }
}
class Light extends Appliance{
    @Override
    public void turnOn(){
        System.out.println("Light is turned on and it is glowing");
    }
}
public class Inherit_Poly_4 {
    public static void main(String[] args) {
        Appliance obj = new Fan();
        Appliance obj1 = new Light();
        obj.turnOn();
        obj1.turnOn();

    }
}
