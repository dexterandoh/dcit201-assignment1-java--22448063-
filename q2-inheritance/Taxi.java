// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Question 2

public class Taxi extends Vehicle {

    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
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