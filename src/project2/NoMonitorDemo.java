package project2;

public class NoMonitorDemo {

    public static void main(String[] args) throws InterruptedException {
        NoMonitorDemo noMonitorDemo = new NoMonitorDemo();
//        noMonitorDemo.test();

        Thread t1 = new Thread(noMonitorDemo::waitTest);
        Thread t2 = new Thread(noMonitorDemo::notifyTest);

        t1.start();
        Thread.sleep(100);
        t2.start();
    }


    public synchronized void waitTest() {
        System.out.println("::::: start waiting ::::");
        try {
            wait();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("::::: stop waiting ::::");
    }

    public synchronized void notifyTest() {
        System.out.println("::::: start notify ::::");
        notify();
        System.out.println("::::: done notify ::::");
    }


    /*
        --- IMPORTANT ---
        1. notify, notify all and wait should be called inside the synchornized block
        2. otherwise it will throw java.lang.IllegalMonitorStateException
     */
    public void test() throws InterruptedException {
        notify();
        notifyAll();
        wait();
    }
}
