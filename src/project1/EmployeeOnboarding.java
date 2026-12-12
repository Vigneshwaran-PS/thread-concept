package project1;

import com.sun.source.doctree.SeeTree;

import java.util.concurrent.atomic.AtomicBoolean;

public class EmployeeOnboarding {

    public static void main(String[] args) {

        try {

            long start = System.currentTimeMillis();
            String emp = "100";
            AtomicBoolean isEmpCreated = new AtomicBoolean(false);
            AtomicBoolean isEmailCreated = new AtomicBoolean(false);
            AtomicBoolean isRoleAssigned = new AtomicBoolean(false);

            Runnable createEmployee = () -> EmployeeOnboarding.createEmployee(emp,isEmpCreated);
            Runnable createemail = () -> EmployeeOnboarding.createCorporateEmail(emp,isEmailCreated);
            Runnable assignRole = () -> EmployeeOnboarding.assignApplicationAccess(emp,isRoleAssigned);


            Thread t1 = new Thread(createEmployee, "Thread-1-create-emp");
            Thread t2 = new Thread(createemail, "Thread-2-create-email");
            Thread t3 = new Thread(assignRole, "Thread-3-assign-role");


            t1.start();
            t2.start();
            t3.start();

            Thread.sleep(1000);
            t2.interrupt();


            t1.join();
            t2.join();
            t3.join();

            long end = System.currentTimeMillis();

            if(isEmpCreated.get() && isEmailCreated.get() && isRoleAssigned.get()){
                System.out.println("Employee onboarding completed");
            }else{
                System.err.println("Failed to create empolyee");
            }
            System.out.println("Total time to complete employee process "+ (end - start) + " ms");

        }catch (InterruptedException e){
            System.err.println("InterruptedException occurred "+e);
        }catch (Exception e){
            System.err.println("Exception occurred "+e);
        }
    }


    public static void createEmployee(String emp, AtomicBoolean isEmpCreated) {
        try {
            long start = System.currentTimeMillis();
            sleep(3000);
            long end = System.currentTimeMillis();
            System.out.println("Employee created " + emp);
            System.out.println("Thread name " + Thread.currentThread().getName());
            System.out.println("Total time taken for creating employee " + (end-start) + " ms");
            isEmpCreated.set(true);
        }catch (Exception e){
            System.out.println("Exception occured during creating emp" +e);
        }
    }

    public static void createCorporateEmail(String emp, AtomicBoolean isEmailCreated) {
        try {
            long start = System.currentTimeMillis();
            sleep(5000);
            long end = System.currentTimeMillis();
            System.out.println("Email created for " + emp);
            System.out.println("Thread name " + Thread.currentThread().getName());
            System.out.println("Total time taken for creating email " + (end-start) + " ms");
            isEmailCreated.set(true);
        }catch (Exception e){
            System.out.println("Exception occured during creating email" +e);
        }
    }

    public static void assignApplicationAccess(String emp, AtomicBoolean isRoleAssigned ){
        try {
            long start = System.currentTimeMillis();
            sleep(2000);
            long end = System.currentTimeMillis();
            System.out.println("Roles assigned for " + emp);
            System.out.println("Thread name " + Thread.currentThread().getName());
            System.out.println("Total time taken for assigning roles " + (end-start) + " ms");
            isRoleAssigned.set(true);
        }catch (Exception e){
            System.out.println("Exception occured during assinging role" +e);
        }
    }

    private static void sleep(int sleep) throws InterruptedException {
        try {
            Thread.sleep(sleep);
        }catch(InterruptedException e) {
            throw e;
        }
    }

}
