// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Question 2

public class IntercityBus extends Vehicle {

    private final String company;

    public IntercityBus(String reg, int capacity,
                        double baseFare, String company) {

        super(reg, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public double calculateFare(double distance) {
        return baseFare * distance;
    }

    @Override
    public String getDetails() {
        return super.getDetails() +
               " | Company: " + company;
    }
}