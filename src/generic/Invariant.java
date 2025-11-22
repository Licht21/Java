package generic;

public class Invariant {
    public static void main(String[] args) {
        DataGeneric<String> dataGeneric = new DataGeneric<>("Aulia");
//        Error due Invariant
//        DataGeneric<Object> dataGenericObject = dataGeneric;
    }
}
