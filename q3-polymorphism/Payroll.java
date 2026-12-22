// Name: Nyansah Richard
// Student ID: 22469118
// Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee c) {
            return e.getName() + " made sales of GHS "
                    + String.format("%.2f", c.getSalesTotal()) + ".";
        }

        if (e instanceof Intern) {
            return e.getName() + " receives a fixed stipend of GHS 1200.00.";
        }

        return e.getName() + " is a salaried employee.";
    }
}