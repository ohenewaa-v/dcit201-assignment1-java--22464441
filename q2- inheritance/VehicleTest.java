// Name: YOUR NAME, Student ID: YOUR ID, Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GT-2045-23", 15, 5.0, "Madina - Circle"),
            new Taxi("GR-1111-24", 10.0, true),
            new IntercityBus("AS-3322-22", 45, 50.0, "STC"),
            new VipBus("GW-7788-24", 30, 80.0, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
