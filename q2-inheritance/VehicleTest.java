// Name: Your Name
// Student ID: Your Student ID
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.0),
            new Trotro("GT-2345-24", 18, 3.0, "Circle to Madina"),
            new Taxi("GW-3456-24", 10.0, true),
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
            System.out.printf("Fare for %.1f km: GHS %.2f%n",
                    distance, vehicle.calculateFare(distance));
            System.out.println("--------------------------------");
        }

        System.out.println("\nAll vehicle tests completed.");
    }
}
