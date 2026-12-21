package project2;

import java.util.concurrent.*;

public class SCheduleDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Future<String> future1 = executorService.submit(() -> {
            System.out.println("Schedule task running  - 1");
            return "Done 1";
        });

        System.out.println("Main method continued");

        Future<String> future2 = executorService.submit(() -> {
            System.out.println("Schedule task running - 2");
            return "Done 2";
        });

        System.out.println(future1.get());
        System.out.println(future2.get());

        executorService.shutdown();

    }
}
