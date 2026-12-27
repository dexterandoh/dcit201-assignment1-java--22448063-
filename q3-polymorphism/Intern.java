// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Assignment: Q3 - Polymorphism

public class Intern extends Employee {
    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }

    @Override
    public String getDescription() {
        return "is an intern.";
    }
}
