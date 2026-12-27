// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Assignment: Q3 - Polymorphism

public class Payroll {
    private Payroll() {
    }

    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            throw new IllegalArgumentException("Employee list cannot be null.");
        }

        double total = 0.0;
        for (Employee employee : staff) {
            total += requireEmployee(employee).calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        if (!Double.isFinite(percent) || percent < 0) {
            throw new IllegalArgumentException("Bonus percentage must be finite and non-negative.");
        }
        return requireEmployee(employee).calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        Employee validEmployee = requireEmployee(employee);
        return validEmployee.getName() + " " + validEmployee.getDescription();
    }

    private static Employee requireEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        return employee;
    }
}
