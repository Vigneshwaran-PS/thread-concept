package project1;

import java.util.concurrent.*;

public class ScheduledTaskDemo {

    public static void main(String[] args) {

        ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();
        try {
            ScheduledFuture<?> result = executorService.schedule(ScheduledTaskDemo::test,2, TimeUnit.SECONDS);

            System.out.println("main: reminder scheduled");

            System.out.println(result.get());
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            executorService.shutdown();
        }
    }

    private static String test() {
        System.out.println("Thread Name " + Thread.currentThread().getName());
        return "Reminder: order 123 is still unpaid";
    }
}
