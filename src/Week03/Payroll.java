package Week03;


public class Payroll {

    // Function 1: Manager's salary
    public double managerSalary(double fixedSalary, double bonus) {
        return fixedSalary + bonus;
    }

    // Function 2: Clerk's salary
    public double clerkSalary(double fixedSalary, int overtimeHours, double overtimeRate) {
        return fixedSalary + (overtimeHours * overtimeRate);
    }

    // Function 3: Contract Worker's salary
    public double contractWorkerSalary(int hoursWorked, double commissionPerHour) {
        return hoursWorked * commissionPerHour;
    }

    public static void main(String[] args) {

        Payroll payroll = new Payroll();

        // Manager
        double managerPay = payroll.managerSalary(2000, 500);
        System.out.println("Manager Salary: " + managerPay);

        // Clerk
        double clerkPay = payroll.clerkSalary(1200, 10, 15);
        System.out.println("Clerk Salary: " + clerkPay);

        // Contract Worker
        double contractPay = payroll.contractWorkerSalary(80, 20);
        System.out.println("Contract Worker Salary: " + contractPay);
    }
}
