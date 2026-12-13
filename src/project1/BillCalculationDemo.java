package project1;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class BillCalculationDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        int orderTotal = 1000;

        Future<Double> taxFuture = executorService.submit(() -> calculateBill(orderTotal,5));
        Future<Double> serviceFuture = executorService.submit(() -> calculateBill(orderTotal,10));

        Double tax = taxFuture.get();
        Double service = serviceFuture.get();


        System.out.println("Tax = " + tax);
        System.out.println("Service Fee = " + service);
        System.out.println("Grand Total = " + (tax+service+orderTotal));

        executorService.shutdown();
    }

    private static Double calculateBill(int orderTotal, int val) {
        System.out.println("Thread name :"+Thread.currentThread().getName());
        return (double) ((orderTotal * val) /100);
    }

}
