package OOPs;

import OOPs.statics.Constant;

public class PersonApp {
    public static void main(String[] args) {
        Person person1 = new Person("Aulia");
        person1.sayHello();
        person1.name = "Muhammad Yusuf Aulia";
        System.out.println(person1);
        System.out.println(person1.name);
        System.out.println(person1.gender);
        person1.sayHello();
        System.out.println(Constant.name);

        Person person2 = new Person("Eko",10);
        person2.sayHello();
    }
}
