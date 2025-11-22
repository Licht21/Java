package OOPs.polymorph;

class Bird extends Animal{
    Bird(String name) {
        super(name);
    }

    String cukurukuk() {
        return "cukurukuk";
    }

    @Override
    void sayHello() {
        System.out.println("This is from bird");
    }
}
