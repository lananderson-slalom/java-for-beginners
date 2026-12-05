package practicecollections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class practicecollections {
    public static void main(String[] args) {
        // List<String> list = new ArrayList<>();
        Set<String> set = new HashSet<>();
        // list.add("one");
        // list.add("one");
        // list.add("two");
        // list.add("three");
        // list.add(4, "four");
        set.add("one");
        set.add("one");
        set.add("two");
        set.add("three");
        // System.out.println(list.size());
        // System.out.println(list);
        System.out.println(set.size());
        System.out.println(set);

        // list.forEach(value -> System.out.println(value));
        // // does the same thing as line above
        // for (String value : list) {
        // System.out.println(value);
        // }
        set.forEach(value -> System.out.println(value));
        // does the same thing as line above
        for (String value : set) {
            System.out.println(value);
        }
    }
}
