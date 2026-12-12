package project1;

public class ThreadLifecycleDemo {

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            System.out.println("Thread Name : " + Thread.currentThread().getName());
            System.out.println("Thread state 1 "+ Thread.currentThread().getState());
            try {
                Thread.sleep(3000);
                System.out.println("Thread state 2 "+ Thread.currentThread().getState());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        System.out.println("Thread state 3 "+ t1.getState());

        t1.start();

        Thread.sleep(3000);

        System.out.println("Thread state 4 "+ t1.getState());

        Thread.sleep(5000);

        System.out.println("Thread state 5 "+ t1.getState());
    }
}
