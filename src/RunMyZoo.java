public class RunMyZoo {
    public static void main(String[] args) {
        System.out.println("Mx. Bradford's ZOOO!!!!!!!!!");
        RunMyZoo r = new RunMyZoo();
    }
    public RunMyZoo(){
        Elephant e = new Elephant();
        System.out.println (e.getTuskLength());
        System.out.println(e.getweight());
        System.out.println(e.getName());
        System.out.println(e.getColor());
        System.out.println(e.isAlive());

        Gorilla h = new Gorilla();
        h.walk();
        h.eat();

        Pengiun p = new Pengiun();
        p.fly();

        Parrot par = new Parrot();
        par.fly();
        par.sing();
        par.talk();
        par.talk("Lalala");
    }
}

