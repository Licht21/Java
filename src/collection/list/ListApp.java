package collection.list;

import java.util.ArrayList;
import java.util.LinkedList;

public class ListApp {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        LinkedList<String> names1 = new LinkedList<>();

        names.add("Muhammad");
        names.add("Yusuf");
        names.add("Aulia");

        names1.add("Muhammad");
        names1.add("Muhammad");
        names1.add("Muhammad");

        for (String name : names) {
            System.out.println(name);
        }
        for (String name : names1) {
            System.out.println(name);
        }
    }
}
