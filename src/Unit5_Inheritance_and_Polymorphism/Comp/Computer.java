package Unit5_Inheritance_and_Polymorphism.Comp;

public class Computer
{
    private int screenSize;
    private int memory;

    public Computer() {
    }

    public Computer(int memory, int screenSize) {

    }

    public void setScreenSize(int screenSize) {
        this.screenSize = screenSize;
    }

    public void setMemory(int memory) {
        this.memory = memory;
    }

    public int getScreenSize() {
        return screenSize;
    }

    public int getMemory() {
        return memory;
    }
}