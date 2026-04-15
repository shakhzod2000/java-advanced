package shakhzod.executive_framework.executors;

import java.time.Duration;
import java.time.LocalTime;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.stream.Collectors;


public class CompletableFuturesDemo {
    public static void show() {
        Supplier<Integer> task = () -> 1;
        var future = CompletableFuture.supplyAsync(task);
        try {
            var result = future.get();
            System.out.println(result);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        // future.thenRun(() -> System.out.println("b"));
    }

    public static void show2() {
        var future = CompletableFuture.supplyAsync(() -> 1); // async task
        // thenRunAsync — IGNORES the result (1)
        future.thenRunAsync(() -> {
            System.out.println("Thread: " + Thread.currentThread().getName());
            System.out.println("Done");
        }).join(); // main thread waits for the task to complete

        System.out.println("Thread: " + Thread.currentThread().getName());
    }

    public static void show3() {
        var future = CompletableFuture.supplyAsync(() -> 1); // async task
        // thenAcceptAsync — RECEIVES the result (1)
        future.thenAcceptAsync(result -> {
            System.out.println("Thread: " + Thread.currentThread().getName());
            System.out.println("Result: " + result);
        });
        // }).join(); // main thread waits for the task to complete

        System.out.println("Thread: " + Thread.currentThread().getName());
    }

    public static void show4() {
        var future = CompletableFuture.supplyAsync(() -> 1); // async task
        // thenApplyAsync — TRANSFORMS the result (1 -> 2)
        future.thenApplyAsync(result -> {
            System.out.println("Thread: " + Thread.currentThread().getName());
            System.out.println("Result: " + result);
            return result + 1;
        });
        // }).join(); // main thread waits for the task to complete

        System.out.println("Thread: " + Thread.currentThread().getName());
    }
    

    public static void show5() {
        // .supplyAsync() runs on another/daemon Thread
        var future = CompletableFuture.supplyAsync(() -> {
            System.out.println("Getting the curr weather...");
            throw new IllegalStateException();
        });
        
        try {
            // .exceptionally creates a new CompletableFuture object if an exception is thrown
            // .get() returns the result of the CompletableFuture
            var temp = future.exceptionally(ex -> 1).get();
            System.out.println(temp);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }
    

    public static int toFahrenheit(int celsius) {
        return (int) (celsius * 1.8 + 32);
    }

    public static void show6() {
        var future = CompletableFuture.supplyAsync(() -> 20);
        future
            .thenApply(CompletableFuturesDemo::toFahrenheit)
            .thenAccept(f -> System.out.println(f));
    }
    

    public static void show7() {
        var future = CompletableFuture.supplyAsync(() -> "email");
        future
            .thenCompose(email -> CompletableFuture.supplyAsync(() -> "playlist"))
            .thenAccept(playlist -> System.out.println(playlist));
    }

    // get email
    public static CompletableFuture<String> getUserEmailAsync() {
        return CompletableFuture.supplyAsync(() -> "email");
    }
    
    // get playlist
    public static CompletableFuture<String> getPlaylistAsync(String email) {
        return CompletableFuture.supplyAsync(() -> "playlist");
    }
    
    public static void show8() {
        getUserEmailAsync()
            .thenCompose(CompletableFuturesDemo::getPlaylistAsync)
            .thenAccept(playlist -> System.out.println(playlist));
    }


    public static void show9() {
        var first = CompletableFuture
            .supplyAsync(() -> "20USD")
            .thenApply(str -> {
                var price = str.replace("USD", "");
                return Integer.parseInt(price);
            }); // price
        var second = CompletableFuture.supplyAsync(() -> 0.9); // exchange rate for euro

        first
            .thenCombine(second, (price, exchangeRate) -> price * exchangeRate)
            .thenAccept(result -> System.out.println(result));
    }
    

    public static void show10() {
        var first = CompletableFuture.supplyAsync(() -> 1);
        var second = CompletableFuture.supplyAsync(() -> 2);       
        var third = CompletableFuture.supplyAsync(() -> 3);

        var all = CompletableFuture.allOf(first, second, third); // runs on main thread
        // .thenRun runs on daemon thread
        all.thenRun(() -> {
            try {
                var firstResult = first.get(); // blocking
                var threadName = Thread.currentThread().getName();
                System.out.println("Thread: " + threadName + " completed");
                System.out.println("First result: " + firstResult);
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        });
    }

    public static void show11() {
        var first = CompletableFuture.supplyAsync(() -> {
            LongTask.simulate();
            return 20;
        });
        var second = CompletableFuture.supplyAsync(() -> 30);

        CompletableFuture
            .anyOf(first, second)
            .thenAccept(temp -> System.out.println(temp));
    }
    
    public static void show12() {
        var future = CompletableFuture.supplyAsync(() -> {
            LongTask.simulate();
            return 1;
        });

        try {
            var res = future
                    .completeOnTimeout(10, 1, TimeUnit.SECONDS)
                    .get();
            System.out.println(res);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }

    public static void show13() {
        var start = LocalTime.now();
        var service = new FlightService();
        var futures = service.getQuotes()
                .map(future -> future.thenAccept(
                                quote -> System.out.println(quote)))
                // converting Stream to List
                .collect(Collectors.toList());

        CompletableFuture
        // new CompletableFuture[0] tells to create CompletableFuture type of array 
        // [0] is the size of array, size doesn't matter — Java will create a correctly-sized array automatically. [0] is just a convention.
            .allOf(futures.toArray(new CompletableFuture[0]))
            .thenRun(() -> {
                var end = LocalTime.now();
                var duration = Duration.between(start, end);
                System.out.println("Retrieved all quotes in " + duration.toMillis() + " ms");
            });

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        show13();
    }
}
