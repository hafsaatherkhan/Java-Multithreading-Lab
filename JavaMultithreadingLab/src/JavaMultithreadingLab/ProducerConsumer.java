
package JavaMultithreadingLab;

// Shared resource
class SharedBuffer {

    private final int[] buffer = new int[3];

    private int count = 0;
    private int in = 0;
    private int out = 0;

    // Producer adds items
    public synchronized void produce(int item)
            throws InterruptedException {

        // Wait if buffer is full
        while (count == buffer.length) {

            System.out.println("Buffer full. Producer waiting.");

            ActivityLogger.log("Producer waiting: Buffer full");

            wait();
        }

        buffer[in] = item;

        in = (in + 1) % buffer.length;

        count++;

        System.out.println("Produced: " + item);

        ActivityLogger.log("Produced item: " + item);

        // Notify waiting threads
        notifyAll();
    }

    // Consumer removes items
    public synchronized int consume()
            throws InterruptedException {

        // Wait if buffer is empty
        while (count == 0) {

            System.out.println("Buffer empty. Consumer waiting.");

            ActivityLogger.log("Consumer waiting: Buffer empty");

            wait();
        }

        int item = buffer[out];

        out = (out + 1) % buffer.length;

        count--;

        System.out.println("Consumed: " + item);

        ActivityLogger.log("Consumed item: " + item);

        // Notify waiting threads
        notifyAll();

        return item;
    }
}


// Producer thread
class Producer extends Thread {

    private final SharedBuffer buffer;

    public Producer(SharedBuffer buffer) {

        this.buffer = buffer;
    }

    @Override
    public void run() {

        try {

            for (int i = 1; i <= 5; i++) {

                buffer.produce(i);

                Thread.sleep(500);
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }

        ActivityLogger.log("Producer finished");
    }
}


// Consumer thread
class Consumer extends Thread {

    private final SharedBuffer buffer;

    public Consumer(SharedBuffer buffer) {

        this.buffer = buffer;
    }

    @Override
    public void run() {

        try {

            for (int i = 1; i <= 5; i++) {

                buffer.consume();

                Thread.sleep(1000);
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }

        ActivityLogger.log("Consumer finished");
    }
}


// Main class
public class ProducerConsumer {

    public static void main(String[] args) {

        SharedBuffer buffer = new SharedBuffer();

        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.setName("Producer");
        consumer.setName("Consumer");

        // Start both threads
        producer.start();
        consumer.start();

        try {

            // Wait for both threads
            producer.join();
            consumer.join();

        } catch (InterruptedException e) {

            producer.interrupt();
            consumer.interrupt();

            Thread.currentThread().interrupt();
        }

        System.out.println(
            "Producer-Consumer execution completed."
        );

        ActivityLogger.log("Producer-Consumer completed");
    }
}
