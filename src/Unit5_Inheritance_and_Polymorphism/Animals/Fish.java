package Unit5_Inheritance_and_Polymorphism.Animals;

public class Fish extends Pet {
    private String waterType;

    public Fish(double size, String name, String waterType) {
        super(size, name);
        this.waterType = waterType;
    }

    public String getWaterType() {
        return waterType;
    }

    public void setWaterType(String waterType) {
        this.waterType = waterType;
    }
}
