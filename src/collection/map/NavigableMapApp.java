package collection.map;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapApp {
    public static void main(String[] args) {
        NavigableMap<String,String> names = new TreeMap<>();

        names.put("Aulia","Aulia");
        names.put("Auli","Auli");
        names.put("Aul","Aul");

        System.out.println(names.descendingMap());
        System.out.println(names.containsKey("Aul"));
    }
}
