package collection.map;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class ToArrayApp {
    public static void main(String[] args) {
        Set<String> names = new HashSet<>();

        names.add("Aulia");
        names.add("Muhammad");
        names.add("Yusuf");

        String[] nameArray = names.toArray(new String[]{});
        System.out.println(nameArray.length);
    }
}
