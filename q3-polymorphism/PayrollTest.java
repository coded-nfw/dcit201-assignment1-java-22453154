// Name: Nana Fosu Wiafe | Student ID: 22453154 | Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kofi Annan", "S001", 4500.0),
            new HourlyEmployee("Abena Osei", "S002", 25.0, 170),
            new CommissionEmployee("Yaw Manu", "S003", 2000.0, 15000.0, 0.10),
            new Intern("Efua Darko", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (10%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom bonus (15%%) for %s: GHS %.2f%n%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
