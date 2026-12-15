package carrental;

/** One booking: links a customer to a vehicle for a number of days and tracks the charges. */
public class Rental {
    private static final double LATE_FEE_MULTIPLIER = 1.5; // late days cost 1.5x the daily cost

    private final String rentalId;
    private final Customer customer;
    private final Vehicle vehicle;
    private final int bookedDays;
    private boolean active;
    private double baseCharge;
    private double lateFee;
    private int actualDays;

    public Rental(String rentalId, Customer customer, Vehicle vehicle, int bookedDays) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.bookedDays = bookedDays;
        this.active = true;
        this.baseCharge = vehicle.calculateCharge(bookedDays);
    }

    public String getRentalId() { return rentalId; }
    public Customer getCustomer() { return customer; }
    public Vehicle getVehicle() { return vehicle; }
    public int getBookedDays() { return bookedDays; }
    public boolean isActive() { return active; }
    public double getBaseCharge() { return baseCharge; }
    public double getLateFee() { return lateFee; }
    public int getActualDays() { return actualDays; }
    public double getTotalCharge() { return baseCharge + lateFee; }

    /** Closes the rental. If the vehicle was kept longer than booked, a late fee is added. */
    public void closeRental(int actualDaysUsed) {
        this.actualDays = actualDaysUsed;
        if (actualDaysUsed > bookedDays) {
            int extraDays = actualDaysUsed - bookedDays;
            this.lateFee = extraDays * vehicle.getTotalDailyCost() * LATE_FEE_MULTIPLIER;
        }
        this.active = false;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s %s | %d day(s) | %s",
                rentalId, customer.getName(), vehicle.getBrand(), vehicle.getModel(),
                bookedDays, active ? "ACTIVE" : "RETURNED");
    }
}
