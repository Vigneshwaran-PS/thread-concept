package project1;

import java.util.concurrent.locks.ReentrantLock;

public class LockedWithdrawalDemo {


    private static int balance = 1000;
    private static final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(()->withDraw(1000),"t1");
        Thread t2 = new Thread(()->withDraw(1000),"t2");

        t1.start();
        t2.start();


        t1.join();
        t2.join();

        System.out.println("Balance "+balance);
    }



    private static void withDraw(int amount){
        try {
            lock.lock();
            if(balance >= amount){
                balance-=amount;
            }else{
                System.out.println("Invalid balance");
            }
        }catch (Exception e){
            System.err.println("Exception occurred "+ e);
        }finally {
            if(lock.isHeldByCurrentThread()){
                lock.unlock();
            }
        }
    }

}
