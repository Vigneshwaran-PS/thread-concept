package project1;

public class VolatileCounterDemo {

    private static volatile int counter = 0;

    // volatile alone wont provide thread safe, it only provides visibility
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(
                () -> {
                    for(int i=1; i<=200000; i++){
                        increment();
                    }
                }
        );

        Thread t2 = new Thread(
                () -> {
                    for(int i=1; i<=200000; i++){
                        increment();
                    }
                }
        );

        t1.start();
        t2.start();


        t1.join();
        t2.join();

        System.out.println("Counter "+counter);
    }

    private synchronized static void increment() {
        counter++;
    }
}
