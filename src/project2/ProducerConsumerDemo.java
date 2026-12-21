package project2;

public class ProducerConsumerDemo {

    static class SharedOrder {

        private String order;                       // null = nothing to eat yet
        private final boolean useWhile;

        SharedOrder(boolean useWhile) {
            this.useWhile = useWhile;
        }

        synchronized void consume() throws InterruptedException {
            if (useWhile) {
                while (order == null) {
                    wait();
                }       // recheck after every wake-up
            } else {
                if (order == null) {
                    wait();
                }          // checks only once: the bug
            }

            System.out.println("  " + Thread.currentThread().getName() + " consumed " + order);
            order = null;
        }

        synchronized void produce(String newOrder) {
            order = newOrder;
            System.out.println("  producer put " + newOrder);
            notifyAll();                            // wake every waiting consumer
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("With if:");
        run(false);
        System.out.println("With while:");
        run(true);
    }

    static void run(boolean useWhile) throws InterruptedException {
        SharedOrder shared = new SharedOrder(useWhile);
        Thread c1 = new Thread(() -> consumeQuietly(shared), "consumer-1");
        Thread c2 = new Thread(() -> consumeQuietly(shared), "consumer-2");
        c1.start();
        c2.start();
        waitUntilWaiting(c1, c2);                   // both consumers are inside wait()

        shared.produce("order-1");                  // ONE order, but both consumers wake
        Thread.sleep(200);
        System.out.println("C1 : alive?" + c1.isAlive());
        System.out.println("C2 : alive?" + c2.isAlive());
        if (c1.isAlive() || c2.isAlive()) {         // with while, one consumer went back to wait()
            shared.produce("order-2");
        }

        c1.join();
        c2.join();
    }

    static void consumeQuietly(SharedOrder shared) {
        try {
            shared.consume();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void waitUntilWaiting(Thread... threads) throws InterruptedException {
        for (Thread t : threads) {
            while (t.getState() != Thread.State.WAITING){
                Thread.sleep(1);
            }
        }
    }
}
