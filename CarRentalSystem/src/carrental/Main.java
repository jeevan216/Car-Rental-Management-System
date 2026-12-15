package carrental;

import java.util.List;
import java.util.Scanner;

/** Console menu for the Car Rental Management System. */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final RentalService service = new RentalService();

    public static void main(String[] args) {
        System.out.println("=== Car Rental Management System ===");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: showVehicles(service.getAllVehicles(), "All vehicles"); break;
                case 2: showVehicles(service.getAvailableVehicles(), "Available vehicles"); break;
                case 3: bookVehicle(); break;
                case 4: returnVehicle(); break;
                case 5: showActiveRentals(); break;
                case 6: addVehicle(); break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using the system. Goodbye!");
                    break;
                default: System.out.println("Invalid choice. Please pick 1-7.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. View all vehicles");
        System.out.println("2. View available vehicles");
        System.out.println("3. Book a vehicle");
        System.out.println("4. Return a vehicle");
        System.out.println("5. View active rentals");
        System.out.println("6. Add a new vehicle");
        System.out.println("7. Exit");
    }

    private static void showVehicles(List<Vehicle> list, String title) {
        System.out.println("\n--- " + title + " ---");
        if (list.isEmpty()) {
            System.out.println("No vehicles to show.");
            return;
        }
        for (Vehicle v : list) {
            System.out.println(v);
        }
    }

    private static void bookVehicle() {
        List<Vehicle> available = service.getAvailableVehicles();
        showVehicles(available, "Available vehicles");
        if (available.isEmpty()) {
            return;
        }
        String name = readText("Customer name: ");
        String phone = readText("Phone number: ");
        String vehicleId = readText("Vehicle ID to rent: ");
        int days = readInt("Number of days: ");
        try {
            Vehicle chosen = service.findVehicle(vehicleId);
            if (chosen != null && days > 0) {
                System.out.printf("Estimated charge: Rs.%.2f%n", chosen.calculateCharge(days));
            }
            Rental rental = service.bookVehicle(name, phone, vehicleId, days);
            System.out.println("\nBooking confirmed!");
            System.out.println("Rental ID : " + rental.getRentalId());
            System.out.println("Customer  : " + rental.getCustomer());
            System.out.println("Vehicle   : " + rental.getVehicle().getBrand() + " " + rental.getVehicle().getModel());
            System.out.println("Days      : " + rental.getBookedDays());
            System.out.printf("Charge    : Rs.%.2f%n", rental.getBaseCharge());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Could not book: " + e.getMessage());
        }
    }

    private static void returnVehicle() {
        showActiveRentals();
        if (service.getActiveRentals().isEmpty()) {
            return;
        }
        String rentalId = readText("Rental ID to return: ");
        int actualDays = readInt("Actual number of days used: ");
        try {
            Rental rental = service.returnVehicle(rentalId, actualDays);
            System.out.println("\nVehicle returned. Bill summary:");
            System.out.println("Customer    : " + rental.getCustomer().getName());
            System.out.println("Vehicle     : " + rental.getVehicle().getBrand() + " " + rental.getVehicle().getModel());
            System.out.println("Booked days : " + rental.getBookedDays());
            System.out.println("Actual days : " + rental.getActualDays());
            System.out.printf("Base charge : Rs.%.2f%n", rental.getBaseCharge());
            System.out.printf("Late fee    : Rs.%.2f%n", rental.getLateFee());
            System.out.printf("TOTAL       : Rs.%.2f%n", rental.getTotalCharge());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Could not process return: " + e.getMessage());
        }
    }

    private static void showActiveRentals() {
        List<Rental> active = service.getActiveRentals();
        System.out.println("\n--- Active rentals ---");
        if (active.isEmpty()) {
            System.out.println("No active rentals.");
            return;
        }
        for (Rental r : active) {
            System.out.println(r);
        }
    }

    private static void addVehicle() {
        System.out.println("Vehicle type: 1. Car  2. SUV  3. Luxury");
        int type = readInt("Choose type: ");
        String id = readText("Vehicle ID (e.g. C104): ");
        String brand = readText("Brand: ");
        String model = readText("Model: ");
        double rate = readDouble("Daily rate (Rs.): ");
        try {
            Vehicle v;
            switch (type) {
                case 1: v = new Car(id, brand, model, rate); break;
                case 2: v = new SUV(id, brand, model, rate); break;
                case 3: v = new LuxuryCar(id, brand, model, rate); break;
                default:
                    System.out.println("Invalid vehicle type.");
                    return;
            }
            service.addVehicle(v);
            System.out.println("Vehicle added successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add vehicle: " + e.getMessage());
        }
    }

    // ----- input helpers: keep the program from crashing on bad input -----
    private static String readText(String prompt) {
        String value;
        do {
            System.out.print(prompt);
            value = scanner.nextLine().trim();
        } while (value.isEmpty());
        return value;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
