package shakhzod.lambdas;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;


public class LambdasDemo {
    public static void show1() {
        List<String> list = List.of("a", "b", "c");
        Consumer<String> print = item -> System.out.println(item);
        Consumer<String> printUpperCase = item -> System.out.println(item.toUpperCase());
        
        // Declarative Programming
        // list.forEach(print.andThen(printUpperCase));
        
        Supplier<Double> getRandom = () -> Math.random();
        var random = getRandom.get();
        System.out.println(random);
    }

    public static void show2() {
        Function<String, Integer> map = str -> str.length();
        var len = map.apply("Hello");
        System.out.println(len);
    }

    public static void show3() {
        Function<String, String> replaceColon = str -> str.replace(":", "=");
        Function<String, String> addBraces = str -> "{" + str + "}";
        
        // var res = replaceColon
        //             .andThen(addBraces)
        //             .apply("key:value");

        var res = addBraces.compose(replaceColon).apply("key:value");
        System.out.println(res);
    }

    public static void show4() {
        Predicate<String> isLongerThan5 = str -> str.length() > 5;
        var res = isLongerThan5.test("Helloo");

        Predicate<String> hasLeftBrace = str -> str.startsWith("{");
        Predicate<String> hasRightBrace = str -> str.endsWith("}");
        
        var res2 = hasLeftBrace.and(hasRightBrace).test("{key:value");
        var res3 = hasLeftBrace.or(hasRightBrace).test("{key:value");
        var res4 = hasRightBrace.negate().test("{key:value");
        System.out.println(res4);
    }

    public static void show5() {
        BinaryOperator<Integer> add = (a, b) -> a + b;
        Function<Integer, Integer> square = x -> x * x;
        
        var res = add.andThen(square).apply(2, 3);

        UnaryOperator<Integer> square2 = x -> x * x;
        UnaryOperator<Integer> increment = x -> x + 1;
        
        var res2 = increment.andThen(square2).apply(2);
        System.out.println(res2);
    }
    

    public static void main(String[] args) {
        show5();
    }
}
