package project3;

public class TwoThreadsDemo {
    private static final ThreadLocal<String> USER = new ThreadLocal<>();

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            USER.set("Asha");
            sleep(100);                       // give t2 time to set its own value
            System.out.println(Thread.currentThread().getName() + " reads " + USER.get());
        }, "thread-A");

        Thread t2 = new Thread(() -> {
            USER.set("Ravi");
            System.out.println(Thread.currentThread().getName() + " reads " + USER.get());
        }, "thread-B");

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("main reads " + USER.get());
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}