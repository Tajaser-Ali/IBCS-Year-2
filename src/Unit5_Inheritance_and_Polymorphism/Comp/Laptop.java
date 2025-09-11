package Unit5_Inheritance_and_Polymorphism.Comp;

public class Laptop extends Computer{
    private double batteryLife;

    public double getBatteryLife() {
        return batteryLife;
    }

    public void setBatteryLife(double batteryLife) {
        this.batteryLife = batteryLife;
    }
}
