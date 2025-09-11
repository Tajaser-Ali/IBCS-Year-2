package Unit5_Inheritance_and_Polymorphism.Animals;

public class Loud_Dog extends Dog {

    public Loud_Dog(double size, String name) {
        super(size, name);
    }

    @Override
    public String speak(){
        return super.speak().toUpperCase();
    }
}

class tester{
    public static void main(String[] args) {
        Loud_Dog ld1 = new Loud_Dog(2.5, "Dog");
        System.out.println(ld1.speak());
    }
}