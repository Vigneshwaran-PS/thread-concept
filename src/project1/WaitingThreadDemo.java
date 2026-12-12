package project1;

public class WaitingThreadDemo {

    private boolean ready;
    private final Object object = new Object();

    public static void main(String[] args) throws InterruptedException {

        WaitingThreadDemo demo = new WaitingThreadDemo();

        Thread t1 = new Thread(demo::method,"t1");
        Thread t2 = new Thread(demo::method,"t2");

        t1.start();

        for (int i = 0; i < 10; i++) {
            Thread.sleep(100);
            System.out.println("Thread t1 state is : "+t1.getState());
        }

        t2.start();

        t1.join();
        t2.join();
    }

    public void method(){

        String threadName = Thread.currentThread().getName();

        synchronized (object){
            System.out.println("Thread " + threadName + " inside synchronized block");
            if(threadName.equalsIgnoreCase("t2")){
                ready = true;
                object.notifyAll();
                System.err.println("T2 notified");
//                return;
            }
            while (!ready){
                System.out.println("Thread " + threadName + " inside waiting block");
                try {
                    object.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Thread " + threadName + " interrupted");
                    return;
                }
            }
            System.out.println("Thread " + threadName + " resumed");
        }
        System.out.println("Thread " + Thread.currentThread().getName() + " outside synchronized block");
    }
}
