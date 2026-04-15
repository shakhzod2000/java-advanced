package shakhzod.streams;

import java.util.Arrays;
import java.util.stream.Stream;

public class CreatingStreamsDemo {
    public static void show1() {
        int[] numbers = {1, 2, 3, 4, 5};
        // Arrays.stream(numbers)
        //     .forEach(System.out::println);

        var stream = Stream.generate(() -> Math.random());
        // stream.limit(10).forEach(System.out::println);

        Stream.iterate(1, n -> n + 1)
            .limit(10)
            .forEach(System.out::println);
        
    }
    
    public static void main(String[] args) {
        show1();    
    }
}
