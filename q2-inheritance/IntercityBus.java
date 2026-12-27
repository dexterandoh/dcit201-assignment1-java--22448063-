// Name: Your Name
// Student ID: Your Student ID
// Question 2

public class IntercityBus extends Vehicle {

    private String company;
    private double baseFare;

    public IntercityBus(String reg, int capacity,
                        double baseFare, String company) {

        super(reg, capacity, baseFare);
        this.company = company;
        this.baseFare = baseFare;
    }

    public String getCompany() {
        return company;
    }

    public double calculateFare(double distance) {
        return baseFare * distance;
    }

    @Override
    public String getDetails() {
        return super.getDetails() +
               " | Company: " + company;
    }
}