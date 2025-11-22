package generic;

public class Contravariant {
    public static void main(String[] args) {
        DataGeneric<Object> dataGeneric = new DataGeneric<>("Aulia");
        DataGeneric<? super String> dataGeneric1 = dataGeneric;

        System.out.println(dataGeneric.getClass());
        System.out.println(dataGeneric1.getClass());
        process(dataGeneric);
    }

    public static void process(DataGeneric<? super String> data) {
        var name = data.getData();
        System.out.println(name.getClass());
    }
}
