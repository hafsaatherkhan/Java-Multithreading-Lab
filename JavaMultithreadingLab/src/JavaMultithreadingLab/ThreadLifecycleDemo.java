package JavaMultithreadingLab;
class CalculationThread extends Thread {

    private volatile boolean running = true;

    public void run() {

        int sum = 0;

        while (running) {

            sum++;

            System.out.println(
                "Calculation Thread: Sum = " + sum
            );

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Calculation interrupted");
                break;
            }
        }

        System.out.println("Calculation Thread stopped.");
    }

    // Graceful stop functionality
    public void stopWorker() {
        running = false;
        interrupt();
    }
}

class LoggingThread extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                "Logging Thread: Recording data " + i
            );

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("Logging interrupted");
                break;
            }
        }

        System.out.println("Logging Thread completed.");
    }
}

public class ThreadLifecycleDemo {

    public static void main(String[] args) {

        CalculationThread t1 = new CalculationThread();
        LoggingThread t2 = new LoggingThread();

        // Start both threads
        t1.start();
        t2.start();

        try {

            // Wait for logging thread to finish
            t2.join();

            System.out.println(
                "Logging completed. Stopping calculation."
            );

            // Stop calculation thread gracefully
            t1.stopWorker();

            // Wait for calculation thread to finish
            t1.join();

        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        System.out.println("All threads completed.");
    }
}
