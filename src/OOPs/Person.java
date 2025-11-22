package OOPs;

class Person {
    String name; final String gender = "Laki-laki";
    int age;

    Person(String name) {
        this.name = name;
    }

    Person(String nameParam, int age) {
        this(nameParam);
        this.age = age;
    }

    void sayHello() {
        System.out.println("Hello " + name);
    }
}
