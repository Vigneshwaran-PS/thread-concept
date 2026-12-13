package project1;

import java.util.concurrent.*;

public class OrderPaymentDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        CompletableFuture<String> orderFuture = CompletableFuture.supplyAsync(
                OrderPaymentDemo::fetchOrder,executorService)
                .thenCompose(OrderPaymentDemo::fetchTransaction);

        String order = orderFuture.join();
        System.out.println("Order : "+order);

        executorService.shutdown();
    }

    private static CompletableFuture<String> fetchTransaction(Integer orderId) {
        try {
            Thread.sleep(3000);
            return CompletableFuture.supplyAsync(
                    () -> "Order and payment details found");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static Integer fetchOrder() {
        try {
            Thread.sleep(1000);
            return 100;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
