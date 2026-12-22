package project2;

import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;

public class FailedPaymentsDemo {
    public static void main(String[] args) {
        List<String> morning = List.of("PAID", "FAILED", "FAILED");
        List<String> afternoon = List.of("FAILED", "PAID", "PAID");
        List<String> evening = List.of("PAID", "FAILED", "PAID");

        try (ForkJoinPool pool = new ForkJoinPool(2)) {
            int total = pool.submit(() -> {
                System.out.println("Parent runs on " + Thread.currentThread().getName());

                ForkJoinTask<Integer> morningTask =
                        ForkJoinTask.adapt(() -> countFailures("Morning", morning));
                ForkJoinTask<Integer> afternoonTask =
                        ForkJoinTask.adapt(() -> countFailures("Afternoon", afternoon));

                morningTask.fork();   // Queued first on the parent worker's deque
                afternoonTask.fork(); // Queued second

                int eveningFailures = countFailures("Evening", evening);

                int afternoonFailures = afternoonTask.join();
                int morningFailures = morningTask.join();

                return morningFailures + afternoonFailures + eveningFailures;
            }).join(); // main waits for the parent task

            System.out.println("Total failed payments: " + total);
        }
    }

    private static int countFailures(String batch, List<String> statuses) {
        int failures = 0;
        for (String status : statuses) {
            if ("FAILED".equals(status)) {
                failures++;
            }
        }

        System.out.printf("%s: %d failed, counted on %s%n",
                batch, failures, Thread.currentThread().getName());
        return failures;
    }
}