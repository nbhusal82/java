// Interface 1
interface Swimmer {
    void swim();  // Abstract method
}

// Interface 2
interface Flyer {
    void fly();   
}

// Class implementing BOTH interfaces (multiple inheritance)
class Duck implements Swimmer, Flyer {
    // Must implement ALL abstract methods
    public void swim() {
        System.out.println("Duck is swimming!");
    }

    public void fly() {
        System.out.println("Duck is flying!");
    }
}
 
public class Main {
    public static void main(String[] args) {
        Duck duck = new Duck();
        duck.swim();  // Output: Duck is swimming!
        duck.fly();   // Output: Duck is flying!
    }
}