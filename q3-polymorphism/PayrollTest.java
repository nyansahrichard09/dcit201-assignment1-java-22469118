// Name: Nyansah Richard
// Student ID: 22469118
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Richard Nyansah", "EMP001", 3000),
            new HourlyEmployee("Comfort Sarpong", "EMP002", 20, 170),
            new CommissionEmployee("Victor Amoah", "EMP003", 2000, 10000, 0.05),
            new Intern("Richmond Mensah", "EMP004")
        };

        System.out.println("EMPLOYEE PAYROLL");
        System.out.println("==============================");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("==============================");

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.println("\nBONUS CALCULATIONS");

        System.out.printf("10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}