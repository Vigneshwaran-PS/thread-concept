package project1;

public class BlockedThreadDemo {

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(
                () -> method(),
                "t1"
        );

        Thread t2 = new Thread(
                () -> method(),
                "t2"
        );

        System.out.println("T1 start-1 " + t1.getState() );
        System.out.println("T2 start-1 " + t2.getState() );

        t1.start();
        t2.start();

        Thread.sleep(1000);

        System.out.println("T1 start-2 " + t1.getState() );
        System.out.println("T2 start-2 " + t2.getState() );

        t1.join();
        t2.join();

        System.out.println("T1 start-3 " + t1.getState() );
        System.out.println("T2 start-3 " + t2.getState() );
    }


    public synchronized static void method()  {
        System.out.println("Thread " + Thread.currentThread().getName() + " entered synchronized block");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
