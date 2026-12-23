// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 3
import java.util.Locale;

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Mensah", "S001", 4000.00),
            new HourlyEmployee("Kwame Asante", "H001", 25.00, 170),
            new CommissionEmployee("Esi Owusu", "C001", 1500.00, 8000.00, 0.05),
            new Intern("Yaw Darko", "I001")
        };

        System.out.println("=== Each employee ===");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.println();
        System.out.println("=== Total payroll ===");
        System.out.println(String.format(Locale.US, "Total payroll: GHS %.2f", Payroll.totalPayroll(staff)));

        System.out.println();
        System.out.println("=== Bonus for " + staff[1].getName() + " ===");
        System.out.println(String.format(Locale.US, "10%% bonus: GHS %.2f", Payroll.calculateBonus(staff[1])));
        System.out.println(String.format(Locale.US, "15%% bonus: GHS %.2f", Payroll.calculateBonus(staff[1], 15)));

        System.out.println();
        System.out.println("=== Descriptions ===");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}