# Car Rental Management System

A console-based car rental application in **Java**, built to practice core **Object-Oriented Programming**.

## Features
- View all vehicles and view only available vehicles
- Book a vehicle (customer name, phone, vehicle ID, number of days)
- Return a vehicle and generate a bill
- Automated rental-charge calculation
- View active rentals
- Add new vehicles to the fleet
- Input validation (invalid IDs, double booking, bad numbers) so the app does not crash

## OOP concepts used
| Concept | Where |
|---|---|
| Encapsulation | Private fields with getters and controlled methods in `Vehicle`, `Rental`, `Customer` |
| Inheritance | `Car`, `SUV`, `LuxuryCar` extend the abstract class `Vehicle` |
| Abstraction | `Vehicle` declares `getType()` and `getInsuranceFeePerDay()` for subclasses to implement |
| Polymorphism | `calculateCharge()` works on any `Vehicle` and uses each subclass's own insurance fee |

## Charge rules
- Daily cost = base daily rate + insurance fee (Car Rs.150, SUV Rs.250, Luxury Rs.500 per day)
- Total = daily cost x days; **10% discount for rentals of 7 days or more**
- Late return: each extra day costs **1.5x** the daily cost

## Project structure
```
src/carrental/
  Vehicle.java        abstract base class
  Car.java, SUV.java, LuxuryCar.java
  Customer.java
  Rental.java         one booking + charge/late-fee logic
  RentalService.java  booking, return and fleet logic
  Main.java           console menu
```

## How to run
**Eclipse:** File > New > Java Project > untick "Use default location" > select this folder (or create a project and copy the `carrental` package into `src`). Right-click `Main.java` > Run As > Java Application.

**Command line (JDK 8+):**
```
mkdir out
javac -d out src/carrental/*.java
java -cp out carrental.Main
```

## Possible improvements
- Save data to a file or a database (JDBC + MySQL)
- Add a GUI or web front end
- Add login for admin and customers
