package carrental;

/** Standard car: inherits everything from Vehicle and only defines its own type and insurance fee. */
public class Car extends Vehicle {
    public Car(String id, String brand, String model, double dailyRate) {
        super(id, brand, model, dailyRate);
    }

    @Override
    public String getType() { return "Car"; }

    @Override
    public double getInsuranceFeePerDay() { return 150.0; }
}
