package carrental;

/** Luxury car: premium vehicle with the highest insurance fee. */
public class LuxuryCar extends Vehicle {
    public LuxuryCar(String id, String brand, String model, double dailyRate) {
        super(id, brand, model, dailyRate);
    }

    @Override
    public String getType() { return "Luxury"; }

    @Override
    public double getInsuranceFeePerDay() { return 500.0; }
}
