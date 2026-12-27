// Name: Dexter kojo Andoh
// Student ID: 22448063
// Assignment: Q3 - Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new HourlyEmployee("Alice Smith", 101, 20.0, 200),
            new HourlyEmployee("Bob Jones", 102, 20.0, 170),
            new CommissionEmployee("Carol White", 103, 2000.0, 50000.0, 0.05),
            new Intern("Dan Brown", 104)
        };

        System.out.println("=== Employees ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: $%.2f%n", Payroll.totalPayroll(staff));

        Employee target = staff[1];
        System.out.printf("%nBonus for %s%n", target.getName());
        System.out.printf("Default (10%%): $%.2f%n", Payroll.calculateBonus(target));
        System.out.printf("Custom (15%%): $%.2f%n", Payroll.calculateBonus(target, 15.0));

        System.out.println("\n=== Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }

    abstract static class Employee {
        private final String name;
        private final int id;

        Employee(String name, int id) {
            this.name = name;
            this.id = id;
        }

        String getName() { return name; }
        int getId() { return id; }
        abstract double calculatePay();

        @Override
        public String toString() {
            return getName() + " (ID: " + getId() + ")";
        }
    }

    static class HourlyEmployee extends Employee {
        private final double hourlyRate;
        private final double hoursWorked;

        HourlyEmployee(String name, int id, double hourlyRate, double hoursWorked) {
            super(name, id);
            this.hourlyRate = hourlyRate;
            this.hoursWorked = hoursWorked;
        }

        @Override
        double calculatePay() {
            double regularHours = Math.min(hoursWorked, 40.0);
            double overtimeHours = Math.max(hoursWorked - 40.0, 0.0);
            return regularHours * hourlyRate + overtimeHours * hourlyRate * 1.5;
        }

        @Override
        public String toString() {
            return super.toString() + " - Hourly Pay: $" + String.format("%.2f", calculatePay());
        }
    }

    static class CommissionEmployee extends Employee {
        private final double baseSalary;
        private final double grossSales;
        private final double commissionRate;

        CommissionEmployee(String name, int id, double baseSalary,
                           double grossSales, double commissionRate) {
            super(name, id);
            this.baseSalary = baseSalary;
            this.grossSales = grossSales;
            this.commissionRate = commissionRate;
        }

        @Override
        double calculatePay() {
            return baseSalary + grossSales * commissionRate;
        }

        @Override
        public String toString() {
            return super.toString() + " - Commission Pay: $" + String.format("%.2f", calculatePay());
        }
    }

    static class Intern extends Employee {
        private static final double INTERN_PAY = 500.0;

        Intern(String name, int id) {
            super(name, id);
 }

        @Override
        double calculatePay() { return INTERN_PAY; }

        @Override
        public String toString() {
            return super.toString() + " - Intern Pay: $" + String.format("%.2f", calculatePay());
        }
    }

    static class Payroll {
        static double totalPayroll(Employee[] staff) {
            double total = 0.0;
            for (Employee employee : staff) {
                total += employee.calculatePay();
            }
            return total;
        }

        static double calculateBonus(Employee employee) {
            return calculateBonus(employee, 10.0);
        }

        static double calculateBonus(Employee employee, double percentage) {
            return employee.calculatePay() * percentage / 100.0;
        }

        static String describe(Employee employee) {
            if (employee instanceof HourlyEmployee) {
                return employee.getName() + " is paid by the hour.";
            }
            if (employee instanceof CommissionEmployee) {
                return employee.getName() + " earns a base salary plus commission.";
            }
            if (employee instanceof Intern) {
                return employee.getName() + " is an intern.";
            }
            return employee.getName() + " is an employee.";
        }
    }
}