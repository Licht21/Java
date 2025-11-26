package collection.map;

import java.util.HashMap;

public class HashMapApp {
    public static void main(String[] args) {
        HashMap<String,String> names = new HashMap<>();
        names.put("firstName","Muhammad");
        names.put("middleName","Yusuf");
        names.put("lastName","Aulia");

        System.out.println(names.get("firstName"));
        System.out.println(names.get("middleName"));
        System.out.println(names.get("lastName"));
    }
}
