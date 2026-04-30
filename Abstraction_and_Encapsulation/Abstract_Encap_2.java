// Create an abstract class Appliance with an abstract method turnOn().
// Implement Fan and Light classes that provide their own turnOn() implementation.
// Demonstrate polymorphism using abstract classes.

abstract class Applicance{
    public abstract void turnOn();
}

class Fan extends Applicance{
    @Override
    public void turnOn() {
        System.out.println("Fan is Turned On");
    }
}

class Light extends Applicance{
    @Override
    public void turnOn() {
        System.out.println("Light is Turned On");
    }
}

public class Abstract_Encap_2 {
    public static void main(String[] args) {
//        Applicance obj = new Fan();
//        Applicance obj1 = new Light();
//
//        obj.turnOn();
//        obj1.turnOn();
        Applicance[] applicances = {new Fan(), new Light()};
        for(Applicance a : applicances){
            a.turnOn();
        }
    }
}
