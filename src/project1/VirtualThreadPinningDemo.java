package project1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThreadPinningDemo {

    public static void main(String[] args) {


        try(ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor()) {

            for(int i=1; i<=10; i++){

                int input = i;
                executorService.submit(() -> {

                    synchronized (new Object()){
                        System.out.println("Input "+ input + " entered");

                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.println("Input "+ input + " completed");
                    }
                });
            }
        }catch (Exception e){
            System.err.println("Exception "+ e);
        }
    }
}
