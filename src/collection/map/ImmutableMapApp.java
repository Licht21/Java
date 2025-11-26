package collection.map;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapApp {
    public static void main(String[] args) {
        Map<String,String> names = Collections.emptyMap();
        Map<String,String> names1 = Collections.unmodifiableMap(new HashMap<>());
        names1.put("Aulia","Aulia");

        System.out.println(names);
    }
}
