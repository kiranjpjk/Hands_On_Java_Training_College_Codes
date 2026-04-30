// Create an interface Playable with a method play(). Implement this interface in classes Guitar and Piano.
// Write a program to call play() on both objects using interface reference.

interface Playable{
    void play();
}
class Guitar implements Playable{
    public void play(){
        System.out.println("Playing a Guitar");
    }
}
class Paino implements Playable{
    public void play(){
        System.out.println("Playing a Paino");
    }
}

public class Abstract_Encap_1 {
    public static void main(String[] args)
    {
        Playable obj1 = new Guitar();
        Playable obj2= new Paino();
        obj1.play();
        obj2.play();
    }
}