package project1;

public class CounterRaceDemo {

    private static int counter = 0;

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(CounterRaceDemo::increment,"t1");
        Thread t2 = new Thread(CounterRaceDemo::increment,"t2");
//        Thread t3 = new Thread(CounterRaceDemo::increment,"t3");
//        Thread t4 = new Thread(CounterRaceDemo::increment,"t4");
//        Thread t5 = new Thread(CounterRaceDemo::increment,"t5");

        t1.start();
        t2.start();
//        t3.start();
//        t4.start();
//        t5.start();

        t1.join();
        t2.join();
//        t3.join();
//        t4.join();
//        t5.join();

        System.out.println("Counter "+counter);

    }

    public synchronized static void increment(){
        for (int i = 0; i < 200000; i++) {
            counter++;
        }
    }
}
