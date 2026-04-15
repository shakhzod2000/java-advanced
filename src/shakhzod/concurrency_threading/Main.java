package shakhzod.concurrency_threading;

public class Main {

    public static void main(String[] args) {
        // System.out.println(Thread.activeCount());
        // System.out.println(Runtime.getRuntime().availableProcessors());

        System.out.println("Main thread: " + Thread.currentThread().getName());

        DownloadFileTask task = new DownloadFileTask();
        Thread thread = new Thread(task);
        thread.start();
    }
}
