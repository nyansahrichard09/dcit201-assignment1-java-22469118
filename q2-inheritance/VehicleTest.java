// Name: Nyansah Richard
// Student ID: 22469118
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 10.00),
            new Trotro("GR-5678-24", 18, 5.00, "Madina to Accra"),
            new Taxi("GR-9012-24", 8.00, true),
            new IntercityBus("GR-3456-24", 50, 20.00, "STC"),
            new VipBus("GR-7890-24", 30, 30.00, "VIP Jeoun", true)
        };

        double distance = 20;

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n",
                    distance, vehicle.calculateFare(distance));
            System.out.println("--------------------------------");
        }
    }
}