import java.util.Locale;

// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Assignment: Q3 - Polymorphism

public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be blank.");
        }
        if (staffId == null || staffId.isBlank()) {
            throw new IllegalArgumentException("Staff ID cannot be blank.");
        }
        if (!Double.isFinite(monthlySalary) || monthlySalary < 0) {
            throw new IllegalArgumentException("Monthly salary must be finite and non-negative.");
        }

        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    protected double getMonthlySalary() {
        return monthlySalary;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Employee";
    }

    public String getDescription() {
        return "is an employee.";
    }

    @Override
    public String toString() {
        return String.format(
                Locale.ROOT,
                "%s (ID: %s) - %s Pay: $%.2f",
                name,
                staffId,
                getRole(),
                calculatePay()
        );
    }
}
