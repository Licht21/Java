package basics.method;

public class MethodIncatation {
    public static void main(String[] args) {
        sayHello("Aulia");
        sayHello();
        System.out.println(add(1,2,3,4,5).getClass());

    }

    static void sayHello(String name){
        System.out.println("Hello " + name);
    }

    static void sayHello() {
        System.out.println("Hello");
    }

    static Integer add(int... nums) {
        Integer placeholder = 0;
        for(int num: nums) {
            placeholder += num;
        }
        return placeholder;
    }
}

