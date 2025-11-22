package generic;

public class BoundedTypeParameterApp {
    public static void main(String[] args) {
        BoundedTypeParameter<Integer> nums = new BoundedTypeParameter<>();
//        Error
//        BoundedTypeParameter<String> names = new BoundedTypeParameter<>();
    }
}
