package project1;

import com.sun.source.doctree.SeeTree;

public class EmployeeOnboarding {

    public static void main(String[] args) {

        try {

            long start = System.currentTimeMillis();
            String emp = "100";

            Runnable createEmployee = () -> EmployeeOnboarding.createEmployee(emp);
            Runnable createemail = () -> EmployeeOnboarding.createCorporateEmail(emp);
            Runnable assignRole = () -> EmployeeOnboarding.assignApplicationAccess(emp);


            Thread t1 = new Thread(createEmployee, "Thread-1-create-emp");
            Thread t2 = new Thread(createemail, "Thread-2-create-email");
            Thread t3 = new Thread(assignRole, "Thread-3-assign-role");


            t1.start();
            t2.start();
            t3.start();

            t1.join();
            t2.join();
            t3.join();

            long end = System.currentTimeMillis();

            System.out.println("Employee onboarding completed");
            System.out.println("Total time to complete employee process "+ (end - start) + " ms");

        }catch (InterruptedException e){
            System.err.println("InterruptedException occurred "+e);
        }catch (Exception e){
            System.err.println("Exception occurred "+e);
        }
    }


    public static void createEmployee(String emp) {
        long start = System.currentTimeMillis();
        sleep(3000);
        long end = System.currentTimeMillis();
        System.out.println("Employee created " + emp);
        System.out.println("Thread name " + Thread.currentThread().getName());
        System.out.println("Total time taken for creating employee " + (end-start) + " ms");
    }

    public static void createCorporateEmail(String emp) {
        long start = System.currentTimeMillis();
        sleep(5000);
        long end = System.currentTimeMillis();
        System.out.println("Email created for " + emp);
        System.out.println("Thread name " + Thread.currentThread().getName());
        System.out.println("Total time taken for creating email " + (end-start) + " ms");
    }

    public static void assignApplicationAccess(String emp) {
        long start = System.currentTimeMillis();
        sleep(2000);
        long end = System.currentTimeMillis();
        System.out.println("Roles assigned for " + emp);
        System.out.println("Thread name " + Thread.currentThread().getName());
        System.out.println("Total time taken for assigning roles " + (end-start) + " ms");
    }

    private static void sleep(int sleep) {
        try {
            Thread.sleep(sleep);
        }catch(InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
