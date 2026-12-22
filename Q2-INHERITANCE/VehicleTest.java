// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 2
public class VehicleTest {

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GT-2001-25", 10.00, true),
            new IntercityBus("GB-3003-25", 50, 15.00, "STC"),
            new VipBus("GV-4004-25", 40, 15.00, "STC", true)
        };

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i].getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicles[i].calculateFare(20));
            System.out.println();
        }
    }
}
