package collection.map;

import java.util.LinkedHashMap;

public class LinkedHashMapApp {
    public static void main(String[] args) {
        LinkedHashMap<String,String> names = new LinkedHashMap<>();

        names.put("first.name","Aulia");
        names.put("first.nam","Aulia");
        names.put("first.ne","Aulia");
        names.put("firstame","Aulia");
        names.put("fi.name","Aulia");

        System.out.println(names.keySet());
    }
}
