// Name: Your Name
// Student ID: Your Student ID
// Question 2

public class Taxi extends Vehicle {

    private boolean airConditioned;
    private double baseFare;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.baseFare = baseFare;
        this.airConditioned = airConditioned;
    }

    public double calculateFare(double km) {
        double fare = baseFare * km;

        if (airConditioned) {
            return fare * 1.20;
        }

        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() +
               " | A/C: " + airConditioned;
    }
}