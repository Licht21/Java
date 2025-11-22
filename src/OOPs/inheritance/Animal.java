package OOPs.inheritance;

public class Animal {
    String name;
    String species;

    Animal(String name) {
        this.name = name;
    }

    void sayHello() {
        System.out.println("Hello, this is a " + this.name);
    }
}
