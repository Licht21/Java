package collection.map;

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapApp {
    public static void main(String[] args) {
        SortedMap<String,String> names = new TreeMap<>();

        names.put("Aulia","Aulia");
        names.put("Auli","Auli");
        names.put("Aul","Aul");

        System.out.println(names);
        System.out.println(names.firstKey());
    }
}
