package collection.queue;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueApp {
    public static void main(String[] args) {
        Queue<String> names = new ArrayDeque<>(10);

        names.add("Aulia");

        for(String name:names) {
            System.out.println(name);
        }
    }
}
