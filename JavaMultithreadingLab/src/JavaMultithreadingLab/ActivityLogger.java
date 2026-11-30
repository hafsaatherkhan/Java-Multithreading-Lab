
package JavaMultithreadingLab;

import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;

public class ActivityLogger {

    // Synchronized method ensures safe file access
    public static synchronized void log(String message) {

        try (
            FileWriter writer = new FileWriter(
                "thread-log.txt", true
            )
        ) {

            String logMessage =
                Instant.now()
                + " | "
                + Thread.currentThread().getName()
                + " | "
                + message
                + System.lineSeparator();

            writer.write(logMessage);

        } catch (IOException e) {

            System.out.println(
                "Logging Error: " + e.getMessage()
            );
        }
    }
}
