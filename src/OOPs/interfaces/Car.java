package OOPs.interfaces;

public interface Car extends HasBrand {
    final String name = "Car";

    void Gas();

    int Wheel();

    default boolean isBig() {
        return true;
    }

    default boolean isSmall() {
        return false;
    }
}
