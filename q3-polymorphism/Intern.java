// Name: Dexter kojo Andoh
// Student ID: 22448063
// Question 3

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId);
    }

    public String getRole() {
        return "Intern";
    }

    public double calculatePay() {
        return 1200.0;
    }

    @Override
    public double earnings() {
        return calculatePay();
    }
}