// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 3
public class HourlyEmployee extends Employee {

    private final double hourlyRate;
    private final int hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        double normalPay = 160 * hourlyRate;
        double extraPay = (hoursWorked - 160) * hourlyRate * 1.5;
        return normalPay + extraPay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}