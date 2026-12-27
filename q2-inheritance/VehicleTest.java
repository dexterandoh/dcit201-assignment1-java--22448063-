// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Question 2

public class VehicleTest {

    private static final double TEST_DISTANCE_KM = 20.0;

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.0),
            new Trotro("GT-2345-24", 18, 3.0, "Circle to Madina"),
            new Taxi("GW-3456-24", 10.0, true),
            new Taxi("GW-4567-24", 10.0, false),
            new IntercityBus("AS-4567-24", 45, 20.0, "STC"),
            new VipBus("GE-5678-24", 40, 30.0, "VIP Transport", true)
        };
        double[] expectedFares = {35.0, 19.0, 240.0, 200.0, 400.0, 900.0};

        System.out.println("=== Vehicle Fare Tests (20.0 km) ===");
        for (int i = 0; i < vehicles.length; i++) {
            assertFare(vehicles[i], expectedFares[i]);
        }

        if (!(vehicles[5] instanceof IntercityBus)) {
            throw new AssertionError("VipBus must extend IntercityBus");
        }
        System.out.println("PASS: VipBus extends IntercityBus");
        System.out.println("All vehicle fare tests passed.");
    }

    private static void assertFare(Vehicle vehicle, double expectedFare) {
        double actualFare = vehicle.calculateFare(TEST_DISTANCE_KM);
        if (Math.abs(actualFare - expectedFare) > 0.000001) {
            throw new AssertionError(
                    vehicle.getClass().getSimpleName()
                            + " fare was GHS " + actualFare
                            + "; expected GHS " + expectedFare
            );
        }

        System.out.printf(
                "PASS: %-12s GHS %.2f%n",
                vehicle.getClass().getSimpleName(),
                actualFare
        );
    }
}
