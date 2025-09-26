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

    public void talk() {
        System.out.println("The parrot says something random");
    }

    public void talk(String Phrase) {
        System.out.println("The parrot says " + Phrase);
    }
}

