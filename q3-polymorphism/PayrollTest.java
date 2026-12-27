// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Assignment: Q3 - Polymorphism

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new HourlyEmployee("Alice Smith", "101", 20.0, 200.0),
            new HourlyEmployee("Bob Jones", "102", 20.0, 170.0),
            new CommissionEmployee("Carol White", "103", 2000.0, 50000.0, 0.05),
            new Intern("Dan Brown", "104")
        };

        checkClose("hourly pay includes overtime", staff[0].calculatePay(), 4400.0);
        checkClose("second hourly employee pay includes overtime", staff[1].calculatePay(), 3500.0);
        checkClose("commission pay includes base salary", staff[2].calculatePay(), 4500.0);
        checkClose("intern receives fixed stipend", staff[3].calculatePay(), 1200.0);
        checkClose("total payroll uses subclass pay calculations",
                Payroll.totalPayroll(staff), 13600.0);
        checkClose("default bonus is 10 percent",
                Payroll.calculateBonus(staff[1]), 350.0);
        checkClose("custom bonus is 15 percent",
                Payroll.calculateBonus(staff[1], 15.0), 525.0);

        HourlyEmployee regularHours = new HourlyEmployee("Test Regular", "105", 20.0, 160.0);
        HourlyEmployee oneOvertimeHour = new HourlyEmployee("Test Overtime", "106", 20.0, 161.0);
        checkClose("160 regular hours have no overtime", regularHours.calculatePay(), 3200.0);
        checkClose("hours above 160 receive overtime rate", oneOvertimeHour.calculatePay(), 3230.0);

        check("hourly description is polymorphic",
                Payroll.describe(staff[0]).equals("Alice Smith is paid by the hour."));
        check("commission description is polymorphic",
                Payroll.describe(staff[2]).equals("Carol White earns a base salary plus commission."));
        check("intern description is polymorphic",
                Payroll.describe(staff[3]).equals("Dan Brown is an intern."));
        check("toString uses the subclass role",
                staff[0].toString().contains("Hourly Pay"));

        System.out.println("All payroll tests passed.");

        System.out.println("\n=== Employees ===");
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal payroll: $%.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("%nBonus for %s%n", staff[1].getName());
        System.out.printf("Default (10%%): $%.2f%n", Payroll.calculateBonus(staff[1]));
        System.out.printf("Custom (15%%): $%.2f%n", Payroll.calculateBonus(staff[1], 15.0));

        System.out.println("\n=== Descriptions ===");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }

    private static void checkClose(String description, double actual, double expected) {
        if (Math.abs(actual - expected) > 0.000001) {
            throw new AssertionError(description + ": expected " + expected + ", got " + actual);
        }
        System.out.println("PASS: " + description);
    }

    private static void check(String description, boolean passed) {
        if (!passed) {
            throw new AssertionError(description);
        }
        System.out.println("PASS: " + description);
    }
}
