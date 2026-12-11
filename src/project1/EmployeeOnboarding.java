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
            System.out.println("Total time to complete employee process "+ (end - start) + " ms");
        }catch (InterruptedException e){
            System.err.println("InterruptedException occurred "+e);
        }catch (Exception e){
            System.err.println("Exception occurred "+e);
        }
    }


    public static void createEmployee(String emp) {
        sleep(3000);
        System.out.println("Employee created " + emp);
    }

    public static void createCorporateEmail(String emp) {
        sleep(5000);
        System.out.println("Email created for " + emp);
    }

    public static void assignApplicationAccess(String emp) {
        sleep(2000);
        System.out.println("Roles assigned for " + emp);
    }

    private static void sleep(int sleep) {
        try {
            Thread.sleep(3000);
        }catch(InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
