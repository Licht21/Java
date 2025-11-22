package OOPs.variable_hiding;

public class App {
    public static void main(String[] args) {
        Child child = new Child();
        child.name = "Muhammad Yusuf Aulia";
        child.sayHello();

        Parent parent = child;
        System.out.println(parent.getClass());
        System.out.println(parent.name);
        parent.sayHello();


    }
}
