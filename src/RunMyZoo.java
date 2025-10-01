public class RunMyZoo {
    public static void main(String[] args) {
        System.out.println("Mx. Bradford's ZOOO!!!!!!!!!");
        RunMyZoo r = new RunMyZoo();

        int[]numbers = {3,100,230,253,671,354,850,191,59,712};
        int i = 0;
        while (i < numbers.length-1){
            int diff = Math.abs(numbers[i+1]-numbers[i]);
            System.out.println("Difference between " + numbers[i] + " and " + numbers[i+1] + ":" + diff);

            if (diff > 500){
                System.out.println("Difference too big!");
                break;
            }

            i++;
        }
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

