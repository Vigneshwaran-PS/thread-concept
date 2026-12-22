package project2;

import java.util.concurrent.Executors;

public class VirtualThreadBasics {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Processors: " + Runtime.getRuntime().availableProcessors());
        System.out.println("main is virtual? " + Thread.currentThread().isVirtual());

        Thread vt = Thread.ofVirtual().start(() -> {
            Thread me = Thread.currentThread();
            System.out.println("Inside: " + me);
            System.out.println("Virtual thread name: " + me.getName());
            System.out.println("virtual? " + me.isVirtual()
                    + ", daemon? " + me.isDaemon()
                    + ", name: '" + me.getName() + "'");
        });

        vt.join();

        var factory = Thread.ofVirtual().name("payment-worker-", 1).factory();
        try (var executor = Executors.newThreadPerTaskExecutor(factory)) {
            for (int i = 1; i <= 2; i++) {
                executor.submit(() ->
                        System.out.println("Named: " + Thread.currentThread().getName()));
            }
        }
    }
}