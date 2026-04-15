package shakhzod.concurrency_threading;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

public class DownloadStatus {
    // implement synchronization using Lock interface
    // volatile(unstable) - don't rely on value in cache of cpu
    // private volatile boolean isDone; // volatile ensures that the changes made by one thread are visible to other threads
    private boolean isDone;

    // AtomicInteger is a thread-safe class that provides atomic operations on an integer, it's faster than synchronized blocks
    // because it uses compare-and-swap (CAS) operation instead of locks
    // private AtomicInteger totalBytes = new AtomicInteger();

    private LongAdder totalBytes = new LongAdder(); // thread-safe adder class that is useful when threads update the value frequently
    // private Lock lock = new ReentrantLock();
    private int totalFiles;

    private Object totalBytesLock = new Object();
    private Object totalFilesLock = new Object();

    public void incrementTotalBytes() {
        // lock.lock();
        // try {
        //     totalBytes++;
        // }
        // finally {
        //     lock.unlock();
        // }
        // synchronized (totalBytesLock) {
        //     totalBytes++;
        // }
        // totalBytes.incrementAndGet(); // multiple threads can modify this field concurrently without waiting for each other
        totalBytes.increment();
    }

    public void incrementTotalFiles() {
        // thread-safe increment
        // 'this' is the monitor object (lock object)
        // synchronized (totalFilesLock) {
        //     totalFiles++;
        // }
        totalFiles++;
    }

    public int getTotalBytes() {
        // return totalBytes.get();
        return totalBytes.intValue(); // returns the sum of all values added to the LongAdder
    }

    public int getTotalFiles() {
        return totalFiles;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone() {
        isDone = true;
    }
}
