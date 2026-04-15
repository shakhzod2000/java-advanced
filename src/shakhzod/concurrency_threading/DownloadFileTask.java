package shakhzod.concurrency_threading;

public class DownloadFileTask implements Runnable {
    
    private DownloadStatus status;

    // public DownloadFileTask() {
    //     this.status = new DownloadStatus();
    // }

    public DownloadFileTask(DownloadStatus status) {
        this.status = status;
    }

    @Override
    public void run() {
        // System.out.println(Thread.currentThread().getId());
        System.out.println(
                "Downloading a file: " + Thread.currentThread().getName());
        for (var i = 0; i < 10_000; i++) {
            if (Thread.currentThread().isInterrupted()) {
                System.out.println("Thread is interrupted");
                return;
            }
            status.incrementTotalBytes();
            // System.out.println("Downloading byte " + i);
        }

        status.setDone();
        // notify all threads that are waiting for the status to be done
        synchronized (status) {
            status.notifyAll();
        }

        System.out.println("Download complete: " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        DownloadFileTask task = new DownloadFileTask();
        Thread thread = new Thread(task);
        thread.start();
        // task.run();
    }

    public DownloadStatus getStatus() {
        return status;
    }
}
