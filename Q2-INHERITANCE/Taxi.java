// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 2
public class Taxi extends Vehicle {

    private final boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 120/100;// Increases fare by 20% for air-conditioned taxis
        }
        return fare;
    }

    @Override
    public String getDetails() {
        if (airConditioned) {
            return super.getDetails() + " | A/C: Yes";
        }
        return super.getDetails() + " | A/C: No";
    }

// @Override
//    public String getRegistrationNumber() {
//    return "GT-0000-00";
//    }
// I converted the method to a comment after trying it in thr terminal for the compilation error message. 
}