package collection.iterator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class ArrayListApp {
    public static void main(String[] args) {
        Collection<String> names = new ArrayList<>();

        names.add("Muhammad");
        names.addAll(Arrays.asList("Yusuf","Aulia"));

        System.out.println(names.toString());

        names.remove("Aulia");
        System.out.println(names);

        System.out.println(names.contains("Yusuf"));
    }
}
