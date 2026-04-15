package shakhzod.streams.collections;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void show() {
        var c1 = new Customer("a", "e1");
        var c2 = new Customer("b", "e2");
        Map<String, Customer> map = new HashMap<>();
        map.put(c1.getEmail(), c1);
        map.put(c2.getEmail(), c2);

        // var unknown = new Customer("unknown", "e3");
        // var customer = map.getOrDefault("e10", unknown);
        var exists = map.containsKey("e1");
        map.replace("e1", new Customer("a++", "e1"));

        for (var customer : map.values()) {
            System.out.println(customer);
        }
        // System.out.println(map);
    }

    public static void main(String[] args) {
        show();
    }
}
