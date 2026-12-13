package project1;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.*;

public class PeriodicTaskDemo {

    private final static CountDownLatch countDownLatch = new CountDownLatch(3);
    private final static CountDownLatch countDownLatch1 = new CountDownLatch(3);
    public static void main(String[] args) {

        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(2);
        try {

            ScheduledFuture<?> scheduledFuture = executorService.scheduleAtFixedRate(
                    PeriodicTaskDemo::test1,
                    0,
                    1,
                    TimeUnit.SECONDS
            );

            ScheduledFuture<?> scheduledFuture1 = executorService.scheduleWithFixedDelay(
                    PeriodicTaskDemo::test2,
                    0,
                    1,
                    TimeUnit.SECONDS
            );

            countDownLatch.await();
            scheduledFuture.cancel(false);

            countDownLatch1.await();
            scheduledFuture1.cancel(false);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("Finally blocked executed");
            executorService.shutdown();
        }
    }

    private static void test1() {
        try {
            Thread.sleep(500);
            System.err.println("Fixed rate scheduler block executed:::::::::::"+ Thread.currentThread().getName());
            countDownLatch.countDown();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static void test2() {
        try {
            Thread.sleep(500);
            System.out.println("Fixed delay schedule block executed:::::::::::"+ Thread.currentThread().getName());
            countDownLatch1.countDown();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
