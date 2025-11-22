package generic;

public class WildCard {
    public static void main(String[] args) {
        print(new DataGeneric<>("Aulia"));
        print(new DataGeneric<>(123));
        print(new DataGeneric<>(true));
    }

    static void print(DataGeneric<?> data) {
        System.out.println(data.getData());
    }
}
