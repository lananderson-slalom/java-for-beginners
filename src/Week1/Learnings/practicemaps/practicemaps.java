package practicemaps;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public class practicemaps {
    public static void main(String[] args) {
        Map<Integer, String> dictonary = new HashMap<>();
        // Can change implementation type AS LONG AS it is paremeterized
        // Properties is NOT paremeterized
        // Map<Integer, String> dictonary = new Properties<>();
        // ConcurrentHashMap IS paremeterized
        // Map<Integer, String> dictonary = new ConcurrentHashMap<>();
        dictonary.put(1, "one");
        dictonary.put(2, "two");
        dictonary.put(3, "three");
        dictonary.put(4, "four");
        dictonary.put(5, "four");
        System.out.println(dictonary.size());
        System.out.println(dictonary);
        dictonary.keySet().forEach(key -> System.out.println(key));
        dictonary.keySet().forEach(key -> System.out.println(dictonary.get(key)));
        dictonary.values().forEach(value -> System.out.println(value));
        dictonary.values().forEach(System.out::println);
    }
}
