package collection.map;

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapApp {
    public static void main(String[] args) {
        Map<Integer, Integer> names = new WeakHashMap<>();

        for(int i = 0; i <= 1000000; i++) {
            names.put(i,i);
        }

        System.gc();

        System.out.println(names.size());
    }
}
