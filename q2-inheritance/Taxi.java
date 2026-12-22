// Name: Nyansah Richard
// Student ID: 22469118
// Question 2: Inheritance

public class Taxi extends Vehicle {

    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare *= 1.20;
        }

        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Air Conditioned: " + airConditioned;
    }
}