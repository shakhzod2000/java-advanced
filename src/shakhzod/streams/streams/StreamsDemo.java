package shakhzod.streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamsDemo {
    private static List<Movie> movies = List.of(
            new Movie("The Matrix", 10, 1999, Genre.THRILLER),
            new Movie("The Dark Knight", 20, 2008, Genre.ACTION),
            new Movie("The Godfather", 30, 1972, Genre.ACTION));


    public static void show1() {
        var count = movies.stream()
                .filter(movie -> movie.getLikes() > 10)
                .count();
        // System.out.println(count);

        movies.stream() // iterates over objects in the list
                .map(Movie::getTitle); // calls getTitle() for each movie obj.
        // .forEach(System.out::println);

        movies.stream() // iterates over objects in the list
                .mapToInt(Movie::getLikes); // calls getLikes() for each movie obj.
        // .forEach(System.out::println);

        var stream = Stream.of(List.of(1, 2, 3), List.of(4, 5, 6));
        // stream.forEach(System.out::println);

        stream.flatMap(list -> list.stream());
        // .forEach(System.out::println);

        Predicate<Movie> isPopular = movie -> movie.getLikes() > 10;

        movies.stream()
                .filter(isPopular)
                .forEach(m -> System.out.println(m.getTitle()));

    }

    public static void show2() {
        movies.stream()
            .limit(2);
            // .forEach(m -> System.out.println(m.getTitle()));
        
        movies.stream()
            .skip(2);
        //     .forEach(m -> System.out.println(m.getTitle()));

        movies.stream()
            .takeWhile(m -> m.getLikes() < 30); // take items while condition is true
        //     .forEach(m -> System.out.println(m.getTitle()));

        movies.stream()
            .dropWhile(m -> m.getLikes() < 30); // drop items while condition is true
        //     .forEach(m -> System.out.println(m.getTitle()));
    }

    public static void show3() {
        movies.stream()
            .sorted(Comparator.comparing(Movie::getTitle).reversed());
        //     .forEach(m -> System.out.println(m.getTitle()));

        movies.stream()
                .map(Movie::getLikes) // calls getLikes() for each movie obj.
                .distinct();
                // .forEach(System.out::println);

        movies.stream()
                .filter(m -> m.getLikes() > 10)
                .peek(m -> System.out.println("Filtered: " + m.getTitle()))
                .map(Movie::getTitle)
                .peek(m -> System.out.println("Mapped: " + m))
                .forEach(System.out::println);
    }

    public static void show4() {
        var res = movies.stream()
        //     .findFirst()
        //     .findAny()
            .max(Comparator.comparing(Movie::getLikes))
            .get();
        // System.out.println(res.getTitle());

        Integer sum = movies.stream()
            .map(Movie::getLikes)
            .reduce(0, Integer::sum);

        // System.out.println(sum);


        var result = movies.stream()
            .filter(m -> m.getLikes() > 10)
        //     .collect(Collectors.toMap(Movie::getTitle, m -> m))
        //     .collect(Collectors.toMap(Movie::getTitle, Function.identity()));
        //     .collect(Collectors.summingInt(Movie::getLikes));
        //     .collect(Collectors.summarizingInt(Movie::getLikes));
            .map(Movie::getTitle)
            .collect(Collectors.joining(", "));

        System.out.println(result);
        
    }

    public static void show5() {
        var movies = List.of(
            new Movie("The Matrix", 10, 1999, Genre.THRILLER),
            new Movie("The Dark Knight", 20, 2008, Genre.ACTION),
            new Movie("The Godfather", 30, 1972, Genre.ACTION)
        );

        var res = movies.stream()
            .collect(Collectors.groupingBy(
                        Movie::getGenre, 
                        Collectors.counting()
                    )
            );
        var res2 = movies.stream()
            .collect(Collectors.groupingBy(
                        Movie::getGenre, 
                        Collectors.mapping(
                            Movie::getTitle, 
                            Collectors.joining(", ")
                        )
                    )
            );
        
        // Partitioning data based on some condition
        var res3 = movies.stream()
            .collect(Collectors.partitioningBy(
                m -> m.getLikes() > 20, 
                Collectors.mapping(
                    Movie::getTitle, 
                    Collectors.joining(", ")
                )
            )
        );
        System.out.println(res3);
    }

    public static void show6() {
        IntStream.rangeClosed(1, 5);
            // .forEach(System.out::println);
        IntStream.range(1, 5)
            .forEach(System.out::println);
    }

    public static void main(String[] args) {
        show6();
    }
}