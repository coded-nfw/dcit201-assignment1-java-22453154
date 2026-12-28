// Name: Nana Fosu Wiafe | Student ID: 22453154 | Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.0, true),
            new IntercityBus("AS-9012-22", 45, 25.0, "STC"),
            new VipBus("GR-3456-25", 30, 25.0, "OA Travel", true)
        };

        double tripKm = 20.0;
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", tripKm, v.calculateFare(tripKm));
        }
    }
}
