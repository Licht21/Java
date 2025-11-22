package OOPs.variable_hiding;

class Child extends Parent{
    String name = super.name;
    Child() {
    }

    @Override
    void sayHello() {
        System.out.println("Hello " + name + " From Child");
    }
}
