package OOPs.abstraction;

public class AbstractionApp {
    public static void main(String[] args) {
//    Error due instatiation on abstract class
        //Person person = new Person();

        Person person = new Person() {
            @Override
            void sayHello() {
                System.out.println("Hello");
            }
        };
        person.sayHello();
        Colleger colleger = new Colleger();
        colleger.sayHello();
    }
}
