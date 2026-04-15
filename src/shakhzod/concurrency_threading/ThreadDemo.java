package shakhzod.concurrency_threading;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ThreadDemo {

    public static void show() {
        Thread thread = new Thread(new DownloadFileTask());
        thread.start();

        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("File is ready to be scanned");
    }

    public static void show2() {
        Thread thread = new Thread(new DownloadFileTask());
        thread.start();

        System.out.println("Thread is running");
        try {
            Thread.sleep(3);
        } catch (InterruptedException e) { // Thread might be sleeping
            e.printStackTrace();
        }

        thread.interrupt();
        System.out.println("Thread is interrupted(ThreadDemo)");
    }

    public static void show3() {
        var status = new DownloadStatus();

        for (var i = 0; i < 10; i++) {
            var thread = new Thread(new DownloadFileTask(status));
            thread.start();
        }
        System.out.println("Thread is running");
    }

    public static void show4() {
        // Race condition example
        var status = new DownloadStatus();
        List<Thread> threads = new ArrayList<>();

        for (var i = 0; i < 10; i++) {
            var thread = new Thread(new DownloadFileTask(status));
            thread.start();
            threads.add(thread);
        }

        for (var thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(status.getTotalBytes());
    }

    public static void show5() {
        // Confining the shared state
        List<Thread> threads = new ArrayList<>();
        List<DownloadFileTask> tasks = new ArrayList<>();

        for (var i = 0; i < 10; i++) {
            var task = new DownloadFileTask();
            tasks.add(task);

            var thread = new Thread(task);
            thread.start();
            threads.add(thread);
        }

        for (var thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        var totalBytes = tasks.stream()
                .map(task -> task.getStatus().getTotalBytes())
                .reduce(0, Integer::sum);

        System.out.println(totalBytes);
    }

    public static void show6() {
        var status = new DownloadStatus();

        var thread1 = new Thread(new DownloadFileTask(status));
        var thread2 = new Thread(() -> {
            while (!status.isDone()) {
                // thread2 needs to acquire the lock to access the shared state (isDone)
                // otherwise it will spin in the while loop
                synchronized (status) { // status is the monitor object
                    try {
                        status.wait(); // sleep this thread and wait for the other thread to notify
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            System.out.println(status.getTotalBytes());
        });

        thread1.start();
        thread2.start();

    }

    public static void show7() {
        Collection<Integer> collection = Collections.synchronizedCollection(new ArrayList<>()); // wraps the arraylist with a synchronized collection

        var thread1 = new Thread(() -> {
            collection.addAll(Arrays.asList(1, 2, 3));
        });

        var thread2 = new Thread(() -> {
            collection.addAll(Arrays.asList(5, 6, 7));
        });

        thread1.start();
        thread2.start();

        try { // main thread can be interrupted while waiting for other threads to finish
            thread1.join(); // pause the 'main'(calling thread) thread until thread1 is finished
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(collection);
    }

    public static void show8() {
        // race condition example
        Map<Integer, String> map = new HashMap<>();
        // thread-safe map
        Map<Integer, String> threadSafeMap = new ConcurrentHashMap<>();
        map.put(1, "a");
        map.get(1);
        map.remove(1);
    }

    // programming to/against interfaces reduces impact of changes in apps
    public static void main(String[] args) {
        show7();
    }
}
