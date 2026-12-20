package project1;

import java.util.concurrent.Callable;

public class CallableDemo {

    public static void main(String[] args) throws Exception {

        Callable<String> callable = new Callable() {
            @Override
            public String call() throws Exception {
                System.out.println("Success 1  "+Thread.currentThread().getName());
                Thread.sleep(2000);
                return "Success 1";
            }
        };


        Callable<String> callable1 = new Callable() {
            @Override
            public String call() throws Exception {
                System.out.println("Success 2  "+Thread.currentThread().getName());
                Thread.sleep(1000);
                return "Success 2";
                
            }
        };

        Thread thread = new Thread(() -> {
            try {
                String result1 = callable.call();
                System.out.println("Result : "+ result1);

                String result2 = callable1.call();
                System.out.println("Result : "+ result2);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });


        thread.start();
    }
}
