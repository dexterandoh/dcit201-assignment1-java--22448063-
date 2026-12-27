// Name: Your Name
// Student ID: Your Student ID
// Question 2

public class Trotro extends Vehicle {

    private String route;
    private double baseFare;

    public Trotro(String reg, int capacity, double baseFare, String route) {
        super(reg, capacity, baseFare);
        this.baseFare = baseFare;
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}