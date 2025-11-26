package collection.map;

import java.util.HashMap;
import java.util.IdentityHashMap;

public class IdentityHashMapApp {
    public static void main(String[] args) {
//        IdentityHashMap<String,String> names = new IdentityHashMap<>();
        HashMap<String,String> names = new HashMap<>();
        names.put("first.name","Aulia");
        names.put("first.nam","Aulia");
        names.put("first.ne","Aulia");
        names.put("firstame","Aulia");
        names.put("fi.name","Aulia");

        String first = "first";
        String dot = ".";
        String name = "name";

        String key = first+dot+name;

        names.put(key,"Muhammad");

        System.out.println(names.get("first.name"));
        System.out.println(names.keySet());
    }
}
