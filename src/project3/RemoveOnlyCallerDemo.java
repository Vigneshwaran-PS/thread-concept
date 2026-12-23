package project3;

public class RemoveOnlyCallerDemo {
    private static final ThreadLocal<String> USER = new ThreadLocal<>();

    public static void main(String[] args) throws InterruptedException {
        USER.set("Asha");                       // main's slot

        Thread other = new Thread(() -> {
            USER.set("Ravi");                   // other's slot
            System.out.println("other before remove: " + USER.get());
            USER.remove();                      // clears only other's slot
            System.out.println("other after remove: " + USER.get());
        }, "other");
        other.start();
        other.join();

        System.out.println("main still has: " + USER.get());
        USER.remove();                          // main must clean its own slot
        System.out.println("main after its own remove: " + USER.get());
    }
}
