package collection.iterator;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class CollectionInterface {
    public static void main(String[] args) {
        Collection<String> names = List.of("Muhammad");
        Collection<String> anotherNames = Arrays.asList("Muhammad","Yusuf");

        for(String name:names) {
            System.out.println(name);
        }

//        anotherNames.addAll(List.of("Aulia"));


        System.out.println(names.getClass());
        System.out.println(anotherNames.getClass());

        List<String> stringNames = List.of("Aulia");
        Collection<String> stringCollection = stringNames;
    }
}
