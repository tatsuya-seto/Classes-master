import java.sql.SQLOutput;

public class Elephant implements Mammal {
    private int tuskLength;
    private int weight;
    private int length;
    private String name;
    private boolean isAlive;
    private String color;
    public Elephant(){
        tuskLength =0;
        weight = 60;
        length = 1;
        name = "Robert";
        isAlive = true;
        color = "Pink";

    }

    public int getTuskLength() {
        return tuskLength;
    }
    public void setTuskLength(int pTuskLength) {
        tuskLength = pTuskLength;
    }

    public int getweight() {
        return weight;
    }
    public void setweight(int pweight) {
        weight = pweight;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public boolean isAlive() {
        return isAlive;
    }
    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }

    @Override
    public void walk() {
        System.out.println("step step step");
    }

    @Override
    public void eat() {
        System.out.println("nom nom");
    }
}
