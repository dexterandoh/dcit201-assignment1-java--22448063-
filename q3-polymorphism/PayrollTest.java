// Name: Your Name
// Student ID: Your Student ID
// Question 3

public class PayrollTest {

    static abstract class Employee {
        public abstract String getName();
        public abstract String getId();
        public abstract double calculateSalary();

        @Override
        public String toString() {
            return getName() + " (" + getId() + ")";
        }
    }

    static class Payroll {
        public static String describe(Employee employee) {
            return String.format("Salary: GHS %.2f", employee.calculateSalary());
        }

        public static double calculateBonus(Employee employee) {
            return calculateBonus(employee, 10.0);
        }

        public static double calculateBonus(Employee employee, double percentage) {
            return employee.calculateSalary() * percentage / 100.0;
        }

        public static double totalPayroll(Employee[] staff) {
            double total = 0.0;
            for (Employee employee : staff) {
                total += employee.calculateSalary();
            }
            return total;
        }
    }

    // Local implementations keep the polymorphism demo self-contained.
    static class HourlyEmployee extends Employee {
        private final String name;
        private final String id;
        private final double hourlyRate;
        private final double hoursWorked;

        HourlyEmployee(String name, String id, double hourlyRate, double hoursWorked) {
            super();
            this.name = name;
            this.id = id;
            this.hourlyRate = hourlyRate;
            this.hoursWorked = hoursWorked;
        }

        @Override
        public String getName() {
            return name;
        }

        public String getId() {
            return id;
        }

        @Override
        public double calculateSalary() {
            double regularHours = Math.min(hoursWorked, 40.0);
            double overtimeHours = Math.max(hoursWorked - 40.0, 0.0);
            return regularHours * hourlyRate + overtimeHours * hourlyRate * 1.5;
        }

        public double calculatePay() {
            return calculateSalary();
        }

        public double getSalary() {
            return calculateSalary();
        }
    }

    static class CommissionEmployee extends Employee {
        private final String name;
        private final String id;
        private final double baseSalary;
        private final double sales;
        private final double commissionRate;

        CommissionEmployee(String name, String id, double baseSalary,
                           double sales, double commissionRate) {
            super();
            this.name = name;
            this.id = id;
            this.baseSalary = baseSalary;
            this.sales = sales;
            this.commissionRate = commissionRate;
        }

        @Override
        public String getName() {
            return name;
        }

        public String getId() {
            return id;
        }

        @Override
        public double calculateSalary() {
            return baseSalary + sales * commissionRate;
        }

        public double calculatePay() {
            return calculateSalary();
        }

        public double getSalary() {
            return calculateSalary();
        }
    }

    static class Intern extends Employee {
        private static final double STIPEND = 500.0;
        private final String name;
        private final String id;

        Intern(String name, String id) {
            super();
            this.name = name;
            this.id = id;
        }

        @Override
        public String getName() {
            return name;
        }

        public String getId() {
            return id;
        }

        @Override
        public double calculateSalary() {
            return STIPEND;
        }

        public double calculatePay() {
            return calculateSalary();
        }

        public double getSalary() {
            return calculateSalary();
        }
    }

    public static void main(String[] args) {

        // Create different employee objects
        Employee[] staff = {

            new HourlyEmployee(
                "Kwame Mensah", "EMP001", 25.0, 140.0
            ),

            new HourlyEmployee(
                "Ama Boateng", "EMP002", 25.0, 180.0
            ),

            new CommissionEmployee(
                "Kofi Asante", "EMP003",
                2000.0, 10000.0, 0.05
            ),

            new Intern(
                "Abena Owusu", "EMP004"
            )
        };

        // Display payroll heading
        System.out.println("===== EMPLOYEE PAYROLL SYSTEM =====");

        // Display each employee's information
        for (Employee employee : staff) {

            System.out.println("\n----------------------------");

            System.out.println(employee.toString());

            System.out.println(Payroll.describe(employee));

            // Calculate default bonus
            double bonus = Payroll.calculateBonus(employee);

            System.out.printf(
                "Default Bonus: GHS %.2f%n", bonus
            );

            // Calculate 15% bonus
            double customBonus =
                Payroll.calculateBonus(employee, 15.0);

            System.out.printf(
                "15%% Bonus: GHS %.2f%n", customBonus
            );
        }

        // Calculate total payroll
        double total = Payroll.totalPayroll(staff);

        System.out.println("\n============================");

        System.out.printf(
            "TOTAL PAYROLL: GHS %.2f%n", total
        );

        System.out.println("============================");
    }
}