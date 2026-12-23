package project3;

public class InheritDemo {
    public static void main(String[] args) throws InterruptedException {
        var user = new InheritableThreadLocal<String>();
        user.set("User A");
        Thread child = new Thread(() -> {
            System.out.println("Child: " + user.get());
            user.set("User B");
            System.out.println("Child updated: " + user.get());
            user.remove();
        });

        child.start();
        child.join();
        System.out.println("Main: " + user.get());
        user.remove();
    }
}
