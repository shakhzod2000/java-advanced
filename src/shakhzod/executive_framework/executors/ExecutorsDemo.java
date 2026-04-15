package shakhzod.executive_framework;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import shakhzod.executive_framework.executors.LongTask;

public class ExecutorsDemo {
    public static void show1() {
        var executor = Executors.newFixedThreadPool(2);
        // System.out.println(executor.getClass().getName());
        // for (var i = 0; i < 10; i++)
        try {
            var future = executor.submit(() -> {
                LongTask.simulate();
                return 1;
            });
            // System.out.println("Task is done: " + future.isDone());
            // System.out.println("Result: " + future.get());
            System.out.println("Do more work");
            try {
                var result = future.get(); // blocking call
                System.out.println("Result: " + result);
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }
        finally {
            executor.shutdown();
        }
    }
    
    public static void main(String[] args) {
        show1();
    }
}
