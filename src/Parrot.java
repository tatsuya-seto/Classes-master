public class Parrot extends Bird {

    public void fly() {
        System.out.println("Wooo");
    }

    public void sing() {
        System.out.println("Lalalala");
    }

    // Implementing the new abstract method
    public void mimic() {
        System.out.println("The parrot is mimicking sounds.");
    }
}
