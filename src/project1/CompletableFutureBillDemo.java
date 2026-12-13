package project1;

import java.util.concurrent.*;

public class CompletableFutureBillDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        int orderTotal = 1000;

        CompletableFuture<Double> taxFuture = CompletableFuture.supplyAsync(
                () -> calculateBill(orderTotal,5),executorService);
        CompletableFuture<Double> servicechargeFuture = CompletableFuture.supplyAsync(
                () -> calculateBill(orderTotal,10),executorService);

        CompletableFuture<Double> grandTotalFuture = taxFuture.thenCombine(
                servicechargeFuture,
                (tax, service) -> orderTotal + tax + service
        );

        System.out.println("Grand Total = " + grandTotalFuture.get());

        executorService.shutdown();
    }

    private static Double calculateBill(int orderTotal, int val) {
        System.out.println("Thread name :"+Thread.currentThread().getName());
        return (double) ((orderTotal * val) /100);
    }
}
