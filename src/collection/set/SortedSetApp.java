package collection.set;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetApp {
    public static void main(String[] args) {
        SortedSet<String> names = new TreeSet<>();

        names.add("Muhammad");
        names.add("Yusuf");
        names.add("Aulia");

        for(String name:names) {
            System.out.println(name);
        }

        SortedSet<Person> anotherNames = new TreeSet<>(new PersonComparator());

        anotherNames.add(new Person("Aulia"));
        anotherNames.add(new Person("Muhammad"));
        anotherNames.add(new Person("Yusuf"));
    }
}
