// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 3
import java.util.Locale;
public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (int i = 0; i < staff.length; i++) {
            total += staff[i].calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return String.format(Locale.US, "%s sold GHS %.2f.", e.getName(), c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}