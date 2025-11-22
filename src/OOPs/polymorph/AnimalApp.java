package OOPs.polymorph;

public class AnimalApp {
    public static void main(String[] args) {
        Animal animal = new Animal("Snake");
        animal.sayHello();

        animal = new Bird("Flamingo");
        animal.sayHello();
//        animal.cukurukuk();

        animal = new Deer("Deer");
        animal.sayHello();

        Bird bird = new Bird("Love");
        bird.cukurukuk();

        sayHello(new Deer("Deer"));
        sayHello(new Bird("Bird"));
        sayHello(new Animal("Cockroach"));

        sayCasting(animal);
    }

    static void sayHello(Animal animal) {
        animal.sayHello();
    }

    static void sayCasting(Animal animal) {
        if(animal instanceof Bird) {
            Bird bird = (Bird) animal;
            bird.sayHello();
        } else if(animal instanceof Deer) {
            Deer deer = (Deer) animal;
            System.out.println(deer.getClass());
            deer.sayHello();
        } else {
            animal.sayHello();
        }
    }
}
