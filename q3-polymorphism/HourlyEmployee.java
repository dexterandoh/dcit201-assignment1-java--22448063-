// Name: Your Name
// Student ID: Your Student ID
// Question 3

public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {

        super(name, staffId);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double calculatePay() {

        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }

        double regularPay = 160 * hourlyRate;
        double overtimeHours = hoursWorked - 160;
        double overtimePay = overtimeHours * hourlyRate * 1.5;

        return regularPay + overtimePay;
    }

    @Override
    public double earnings() {
        return calculatePay();
    }

    public String getRole() {
        return "Hourly";
    }
}