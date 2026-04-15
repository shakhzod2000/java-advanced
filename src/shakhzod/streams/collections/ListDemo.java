package shakhzod.streams.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListDemo {
    public static void show() {
        List<String> list = new ArrayList<>();
        Collections.addAll(list, "a", "c", "a");
        System.out.println(list.subList(0, 2));
    }
}
