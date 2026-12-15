package carrental;

import java.util.ArrayList;
import java.util.List;

/** Business logic: vehicle listing, booking, returns. Keeps all data in memory. */
public class RentalService {
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();
    private int customerCounter = 1;
    private int rentalCounter = 1;

    public RentalService() {
        // Sample fleet so the app is usable immediately.
        vehicles.add(new Car("C101", "Maruti", "Swift", 1200));
        vehicles.add(new Car("C102", "Hyundai", "i20", 1400));
        vehicles.add(new Car("C103", "Honda", "City", 1800));
        vehicles.add(new SUV("S201", "Mahindra", "XUV700", 3000));
        vehicles.add(new SUV("S202", "Toyota", "Fortuner", 4500));
        vehicles.add(new LuxuryCar("L301", "BMW", "5 Series", 7000));
    }

    public void addVehicle(Vehicle vehicle) {
        if (findVehicle(vehicle.getId()) != null) {
            throw new IllegalArgumentException("A vehicle with ID " + vehicle.getId() + " already exists.");
        }
        vehicles.add(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles);
    }

    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                result.add(v);
            }
        }
        return result;
    }

    public Vehicle findVehicle(String id) {
        for (Vehicle v : vehicles) {
            if (v.getId().equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

    public Rental findRental(String rentalId) {
        for (Rental r : rentals) {
            if (r.getRentalId().equalsIgnoreCase(rentalId)) {
                return r;
            }
        }
        return null;
    }

    public List<Rental> getActiveRentals() {
        List<Rental> result = new ArrayList<>();
        for (Rental r : rentals) {
            if (r.isActive()) {
                result.add(r);
            }
        }
        return result;
    }

    /** Books a vehicle. Throws IllegalArgumentException/IllegalStateException for invalid requests. */
    public Rental bookVehicle(String customerName, String phone, String vehicleId, int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Number of days must be at least 1.");
        }
        Vehicle vehicle = findVehicle(vehicleId);
        if (vehicle == null) {
            throw new IllegalArgumentException("No vehicle found with ID " + vehicleId + ".");
        }
        if (!vehicle.isAvailable()) {
            throw new IllegalStateException("Vehicle " + vehicleId + " is already rented.");
        }
        Customer customer = new Customer("CU" + customerCounter++, customerName, phone);
        Rental rental = new Rental("R" + (1000 + rentalCounter++), customer, vehicle, days);
        vehicle.markRented();
        rentals.add(rental);
        return rental;
    }

    /** Processes a return and calculates the final charge (including any late fee). */
    public Rental returnVehicle(String rentalId, int actualDays) {
        Rental rental = findRental(rentalId);
        if (rental == null) {
            throw new IllegalArgumentException("No rental found with ID " + rentalId + ".");
        }
        if (!rental.isActive()) {
            throw new IllegalStateException("Rental " + rentalId + " has already been returned.");
        }
        if (actualDays <= 0) {
            throw new IllegalArgumentException("Actual days used must be at least 1.");
        }
        rental.closeRental(actualDays);
        rental.getVehicle().markReturned();
        return rental;
    }
}
