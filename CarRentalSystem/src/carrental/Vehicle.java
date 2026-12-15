package carrental;

/**
 * Base class for every rentable vehicle.
 * Fields are private (encapsulation) and exposed only through getters/controlled methods.
 * Subclasses (Car, SUV, LuxuryCar) inherit from this class and supply their own type and insurance fee.
 */
public abstract class Vehicle {
    private static final int LONG_RENTAL_DAYS = 7;
    private static final double LONG_RENTAL_DISCOUNT = 0.10; // 10% off for 7+ days

    private final String id;
    private final String brand;
    private final String model;
    private final double dailyRate;
    private boolean available;

    protected Vehicle(String id, String brand, String model, double dailyRate) {
        if (dailyRate <= 0) {
            throw new IllegalArgumentException("Daily rate must be greater than zero.");
        }
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.dailyRate = dailyRate;
        this.available = true;
    }

    public String getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getDailyRate() { return dailyRate; }
    public boolean isAvailable() { return available; }

    // State changes go through methods so the rules stay in one place.
    public void markRented() { this.available = false; }
    public void markReturned() { this.available = true; }

    /** Vehicle category shown to the user, e.g. "Car", "SUV". */
    public abstract String getType();

    /** Extra per-day insurance fee, different for each vehicle type. */
    public abstract double getInsuranceFeePerDay();

    /** Total per-day cost = base rate + insurance. */
    public double getTotalDailyCost() {
        return dailyRate + getInsuranceFeePerDay();
    }

    /** Automated rental-charge calculation for the booked number of days. */
    public double calculateCharge(int days) {
        double total = getTotalDailyCost() * days;
        if (days >= LONG_RENTAL_DAYS) {
            total -= total * LONG_RENTAL_DISCOUNT;
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-9s | %-10s %-12s | Rs.%8.2f/day (+Rs.%.2f insurance) | %s",
                id, getType(), brand, model, dailyRate, getInsuranceFeePerDay(),
                available ? "Available" : "Rented");
    }
}
