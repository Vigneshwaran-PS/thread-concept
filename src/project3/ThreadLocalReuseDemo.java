package project3;

import java.util.concurrent.*;
import java.util.concurrent.Executors;

public class ThreadLocalReuseDemo {
    public static void main(String[] args) throws Exception {
        ThreadLocal<Integer> requestId = new ThreadLocal<>();

        try (ExecutorService worker = Executors.newSingleThreadExecutor()) {
            // Case 1: The task leaves 100 behind on the worker.
            worker.submit(() -> requestId.set(100)).get();
            worker.submit(() -> {
                System.out.println("Without cleanup: " + requestId.get());
            }).get();

            // Case 2: The task clears its value before the worker is reused.
            worker.submit(() -> {
                requestId.set(101);
                try {
                    System.out.println("Working on request: " + requestId.get());
                } finally {
                    requestId.remove();
                }
            }).get();
            worker.submit(() -> {
                System.out.println("With cleanup: " + requestId.get());
            }).get();
        }
    }
}