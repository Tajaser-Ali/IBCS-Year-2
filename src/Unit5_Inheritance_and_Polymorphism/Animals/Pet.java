package Unit5_Inheritance_and_Polymorphism.Animals;


public class Pet extends Animal {
    private double size;
    private String name;

    public Pet(double size, String name) {
        super();
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String speak() {
        return "";
    }
}