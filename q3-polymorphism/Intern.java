// Name: Dexter kojo Andoh
// Student ID: 22448063
// Question 3: Polymorphism

public class Intern extends Employee {
private static final double STIPEND = 1200.0;
    // Constructor
    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    // Override the employee role
    public String getRole() {
        return "Intern";
    }
}