package project1;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OrderPaymentDemo {

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            boolean simulateFailure = true;
            CompletableFuture<String> paymentFuture = fetchOrderAsync(executor)
                    .thenCompose(orderId -> fetchPaymentAsync(orderId, executor, simulateFailure))
                    .exceptionally(error -> {
                        System.err.println("Payment lookup failed: " + error);
                        return "Payment status unavailable";
                    });

            System.out.println(paymentFuture.join());
        } finally {
            executor.shutdown();
        }
    }

    private static CompletableFuture<Integer> fetchOrderAsync(
            ExecutorService executor) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching order on " + Thread.currentThread().getName());
            sleep(1_000);
            System.out.println("Order found: 123");
            return 123;
        }, executor);
    }

    private static CompletableFuture<String> fetchPaymentAsync(
            int orderId, ExecutorService executor, boolean simulateFailure) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching payment for order " + orderId
                    + " on " + Thread.currentThread().getName());
            sleep(2_000);
            if(simulateFailure){
                throw new IllegalStateException("Payment not found");
            }
            return "Payment details found";
        }, executor);
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Lookup interrupted", e);
        }
    }
}