package shakhzod.streams.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class CollectionDemo {
    public static void show() {
        Collection<String> collection = new ArrayList<>();
        Collections.addAll(collection, "a", "b", "c");
        Collection<String> other = new ArrayList<>();
        other.addAll(collection);
        // returns 'false' because different addresses in memory
        System.out.println(collection == other);
        // to check if collections have same contents, use .equals()
        System.out.println(collection.equals(other));
    }
}
