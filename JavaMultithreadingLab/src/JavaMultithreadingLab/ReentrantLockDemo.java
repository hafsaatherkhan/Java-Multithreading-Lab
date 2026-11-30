
package JavaMultithreadingLab;

import java.util.concurrent.locks.ReentrantLock;

// Shared counter resource
class SharedCounter {

    private int count = 0;

    // Create ReentrantLock
    private final ReentrantLock lock = new ReentrantLock();

    public void increment() {

        // Acquire lock
        lock.lock();

        try {

            count++;

            System.out.println(
                Thread.currentThread().getName()
                + " | Counter: " + count
            );

            ActivityLogger.log(
                "Counter incremented: " + count
            );

        } finally {

            // Always release lock
            lock.unlock();
        }
    }

    public int getCount() {

        lock.lock();

        try {

            return count;

        } finally {

            lock.unlock();
        }
    }
}


public class ReentrantLockDemo {

    public static void main(String[] args) {

        SharedCounter counter = new SharedCounter();

        // Task for both threads
        Runnable task = () -> {

            for (int i = 1; i <= 5; i++) {

                counter.increment();
            }
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");

        // Start threads
        t1.start();
        t2.start();

        try {

            // Wait for both threads
            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            t1.interrupt();
            t2.interrupt();

            Thread.currentThread().interrupt();
        }

        System.out.println(
            "Final Counter Value: " + counter.getCount()
        );

        ActivityLogger.log(
            "Final counter value: " + counter.getCount()
        );
    }
}
