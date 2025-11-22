package OOPs.variable_hiding;

class Parent {
    String name;

    Parent() {
    }

    void sayHello() {
        System.out.println("Hello " + this.name + "From Parent");
    }
}
