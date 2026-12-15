package carrental;

/** SUV: larger vehicle with a higher insurance fee. */
public class SUV extends Vehicle {
    public SUV(String id, String brand, String model, double dailyRate) {
        super(id, brand, model, dailyRate);
    }

    @Override
    public String getType() { return "SUV"; }

    @Override
    public double getInsuranceFeePerDay() { return 250.0; }
}
