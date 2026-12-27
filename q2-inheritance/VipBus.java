// Name: Your Name
// Student ID: Your Student ID
// Question 2

public class VipBus {

    private String reg;
    private int capacity;
    private double baseFare;
    private String company;
    private boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare,
                  String company, boolean hasWifi) {

        this.reg = reg;
        this.capacity = capacity;
        this.baseFare = baseFare;
        this.company = company;
        this.hasWifi = hasWifi;
    }

    public double calculateFare(double km) {
        return 1.5 * baseFare * km;
    }

    public String getDetails() {
        return "Registration: " + reg +
               " | Capacity: " + capacity +
               " | Base Fare: " + baseFare +
               " | Company: " + company +
               " | Wi-Fi: " + hasWifi;
    }
}