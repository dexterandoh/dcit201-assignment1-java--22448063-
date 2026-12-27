// Name: Your Name
// Student ID: Your Student ID
// Question 2

class Vehicle {
    protected String plateNumber;
    protected int capacity;
    protected double farePerKm;

    public Vehicle(String plateNumber, int capacity, double farePerKm) {
        this.plateNumber = plateNumber;
        this.capacity = capacity;
        this.farePerKm = farePerKm;
    }

    public double calculateFare(double distance) {
        return distance * farePerKm;
    }

    public String getDetails() {
        return "Plate: " + plateNumber + "\nCapacity: " + capacity
             + "\nFare per km: GHS " + farePerKm;
    }
}

class Trotro extends Vehicle {
    private String route;

    public Trotro(String plateNumber, int capacity, double farePerKm, String route) {
        super(plateNumber, capacity, farePerKm);
        this.route = route;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + "\nRoute: " + route;
    }
}

class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String plateNumber, int capacity, double farePerKm, boolean airConditioned) {
        super(plateNumber, capacity, farePerKm);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double distance) {
        double fare = super.calculateFare(distance);
        return airConditioned ? fare * 1.20 : fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + "\nAir Conditioned: " + airConditioned;
    }
}

class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String plateNumber, int capacity, double farePerKm, String company) {
        super(plateNumber, capacity, farePerKm);
        this.company = company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + "\nCompany: " + company;
    }
}

class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String plateNumber, int capacity, double farePerKm, String company, boolean hasWifi) {
        super(plateNumber, capacity, farePerKm, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double distance) {
        return super.calculateFare(distance) * 1.50;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + "\nWi-Fi: " + hasWifi;
    }
}

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.0),
            new Trotro("GT-2345-24", 18, 3.0, "Circle to Madina"),
            new Taxi("GW-3456-24", 4, 10.0, true),
            new IntercityBus("AS-4567-24", 45, 20.0, "STC"),
            new VipBus("GE-5678-24", 40, 30.0, "VIP Transport", true)
        };

        double distance = 10.0;

        System.out.println("================================");
        System.out.println("      VEHICLE FARE TEST");
        System.out.println("================================");

        for (Vehicle vehicle : vehicles) {
            System.out.println("\nVehicle Type: " + vehicle.getClass().getSimpleName());
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for %.1f km: GHS %.2f%n", distance, vehicle.calculateFare(distance));
            System.out.println("--------------------------------");
        }

        System.out.println("\nAll vehicle tests completed.");
    }
}