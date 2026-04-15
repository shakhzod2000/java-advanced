package shakhzod.streams.collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void show() {
        Set<String> set1 = 
            new HashSet<>(Arrays.asList("a", "b", "c"));
        Set<String> set2 = 
            new HashSet<>(Arrays.asList("c", "b", "d"));
        // Union
        // set1.addAll(set2);

        // Intersection
        // set2.retainAll(set1);
        
        // Difference
        set2.removeAll(set1);
        System.out.println(set2);
        System.out.println(set1);
    }

    public static void main(String[] args) {
        show();
    }
}