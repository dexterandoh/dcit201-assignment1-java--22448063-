// Name: Dexter kojo Andoh
// Student ID: 22448063
// Question 3
public class Payroll {

    // Calculate total payroll
    public static double totalPayroll(Employee[] staff) {

        double total = 0.0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }

        return total;
    }

    // Default bonus: 10%
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Custom bonus percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100.0;
    }

    // Describe employee based on type
    public static String describe(Employee e) {
        return e.getName() +
             " receives pay of GHS " +
               e.calculatePay();
    }
}

// Shared contract for all employee types used by Payroll.
abstract class Employee {
    public abstract String getName();

    public abstract double calculatePay();
}