package project1;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledReminderCancellationDemo {

    public static void main(String[] args) {

        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(2);

        try{
            ScheduledFuture<?> remainder = executorService.schedule(() -> task(), 2, TimeUnit.SECONDS);
            ScheduledFuture<?> payment = executorService.schedule(() -> task1(remainder), 500, TimeUnit.MILLISECONDS);

        }finally {
            executorService.shutdown();
        }
    }

    private static void task1(ScheduledFuture<?> remainder) {
        System.out.println("Payment Done");
        boolean cancel = remainder.cancel(false);
        System.out.println("Reminder cancelled: " + cancel);

    }

    private static void task() {
        try {
            Thread.sleep(500);
            System.out.println("Order 123 is still unpaid");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
