package project2;

public class WaitingThreadDemo {
    private final Object monitor = new Object();
    private boolean ready;

    public static void main(String[] args) throws InterruptedException {
        var demo = new WaitingThreadDemo();
        var waiter = new Thread(demo::awaitReady, "waiter");
        var notifier = new Thread(demo::signalReady, "notifier");
        waiter.start();
        try {
            long deadline = System.nanoTime() + 2_000_000_000L;
            while (waiter.getState() != Thread.State.WAITING) {
                if (System.nanoTime() - deadline >= 0) {
                    throw new IllegalStateException("Waiter did not reach WAITING");
                }

                Thread.sleep(1);
            }

            System.out.println("Waiter state: " + waiter.getState());
        } finally {
            notifier.start();
            notifier.join();
            waiter.join();
        }
    }

    private void awaitReady() {
        synchronized (monitor) {
            try {
                while (!ready) {
                    monitor.wait();
                }

                System.out.println("Waiter: ready is true");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void signalReady() {
        synchronized (monitor) {
            ready = true;
            System.out.println("Notifier: signaling waiters");
            monitor.notifyAll();
        }
    }
}
