package collection.iterator;

import java.util.Iterator;
import java.util.List;

public class IterableApp {
    public static void main(String[] args) {
        Iterable<String> names = List.of("Muhammad", "Yusuf");
        Iterator<String> iterator = names.iterator();

        for (String name : names) {
            System.out.println(name);
        }

        while(iterator.hasNext()) {
            String name = iterator.next();
            System.out.println(name);
        }
    }
}
