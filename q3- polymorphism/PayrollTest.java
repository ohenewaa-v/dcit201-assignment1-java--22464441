// Name: YOUR NAME, Student ID: YOUR ID, Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Asante", "H002", 20, 170),
            new CommissionEmployee("Efua Arthur", "C003", 2000, 30000, 0.05),
            new Intern("Kojo Addo", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
