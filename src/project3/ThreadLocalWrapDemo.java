package project3;

import java.util.concurrent.Executors;

public class ThreadLocalWrapDemo {
    private static final ThreadLocal<String> EMPLOYEE = new ThreadLocal<>();

    static Runnable wrap(Runnable task) {
        String name = EMPLOYEE.get(); // caller thread reads Asha now

        return () -> {
            try {
                EMPLOYEE.set(name);  // worker thread sets its own value
                task.run();
            } finally {
                EMPLOYEE.remove();   // clean up this worker
            }
        };
    }

    static void sendNotification() {
        System.out.println(Thread.currentThread().getName()
                + " notification: " + EMPLOYEE.get());
    }

    public static void main(String[] args) throws Exception {
        try (var executor = Executors.newSingleThreadExecutor(
                task -> new Thread(task, "employee-1"))) {
            EMPLOYEE.set("Asha");
            Runnable wrapped;
            try {
                wrapped = wrap(ThreadLocalWrapDemo::sendNotification);
            } finally {
                EMPLOYEE.remove(); // main can clear its value before submission
            }

            executor.submit(ThreadLocalWrapDemo::sendNotification).get();
            executor.submit(wrapped).get();
            executor.submit(() -> System.out.println(
                    "employee-1 after cleanup: " + EMPLOYEE.get())).get();
        }
    }
}