package collection.set;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetApp {
    public static void main(String[] args) {
//        Navigable is child of SortedSet, it allows us to navigate through set
        NavigableSet<String> names = new TreeSet<>();

        names.add("Muhammad");
        names.add("Yusuf");
        names.add("Aulia");

        System.out.println(names.ceiling("Avmad"));
        System.out.println(names.floor("Ahmad"));

        NavigableSet<String> namesDesc = names.descendingSet();

        for(String name:namesDesc) {
            System.out.println(name);
        }

        NavigableSet<String> Aulia = names.headSet("Aulia",true);

        for(String aulia:Aulia) {
            System.out.println(aulia);
        }
    }
}
