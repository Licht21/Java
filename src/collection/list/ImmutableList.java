package collection.list;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ImmutableList {
    public static void main(String[] args) {
        List<String> collection = Collections.emptyList();
        List<String> singleton = Collections.singletonList("Aulia");
        List<String> unmodifiableList = Collections.unmodifiableList(Arrays.asList("Aulia"));
        List<String> listOf = List.of("Muhammad");

//        Error
//        unmodifiableList.set(0,"Yusuf");
        System.out.println(collection);
        System.out.println(singleton);
        System.out.println(unmodifiableList);
        System.out.println(listOf);
    }
}
