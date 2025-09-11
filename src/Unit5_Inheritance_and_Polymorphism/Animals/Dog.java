package Unit5_Inheritance_and_Polymorphism.Animals;

public class Dog extends Pet {
    private boolean trained;

    public Dog(double size, String name) {
        super(size, name);
    }

    public boolean isTrained() {
        return trained;
    }

    public void setTrained(boolean trained) {
        this.trained = trained;
    }

    @Override
    public String speak() {
        return "Woof";
    }
}
