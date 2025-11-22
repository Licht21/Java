package OOPs.overridemethod;

public class ObjectClassApp {
    public static void main(String[] args) {
        ObjectClass objectClass = new ObjectClass();
        ObjectClass objectClass1 = new ObjectClass();
        objectClass.name = "Aulia";
        objectClass1.name = "Aulia";
        System.out.println(objectClass.toString());
        System.out.println(objectClass.hashCode());
        System.out.println(objectClass1.hashCode());
    }
}
