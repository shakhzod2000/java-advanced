package shakhzod.executive_framework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorsDemo {
    public static void show1() {
        var executor = Executors.newFixedThreadPool(2);
        // System.out.println(executor.getClass().getName());
        // for (var i = 0; i < 10; i++)
        try {
            var future = executor.submit(() -> {
                System.out.println(Thread.currentThread().getName());
                return 1;
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            executor.shutdown();
        }
    }
    
    public static void main(String[] args) {
        show1();
    }
}
