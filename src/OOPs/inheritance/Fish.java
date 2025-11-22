package OOPs.inheritance;

public class Fish extends Animal{
    boolean isShasimiable = true;

    Fish(String name) {
        super(name);
    }

    void sayHello() {
        System.out.println("Hello, this is Fish");
    }

    String getSpecies(){
        return super.species;
    }
}
