// Name: Dexter kojo Andoh
// Student ID: 22448063
// Question 3: Polymorphism

public class HourlyEmployee {

    // Fields
    private String name;
    private String staffId;
    private double hourlyRate;
    private double hoursWorked;

    // Constructor
    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {

        this.name = name;
        this.staffId = staffId;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    // Getter for hourly rate
    public double getHourlyRate() {
        return hourlyRate;
    }

    // Getter for hours worked
    public double getHoursWorked() {
        return hoursWorked;
    }

    // Calculate monthly pay including overtime
    public double calculatePay() {

        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }

        double regularPay = 160 * hourlyRate;
        double overtimeHours = hoursWorked - 160;
        double overtimePay = overtimeHours * hourlyRate * 1.5;

        return regularPay + overtimePay;
    }

    // Return employee role
    public String getRole() {
        return "Hourly";
    }
}