
import java.util.ArrayList;
import java.util.Scanner;

public class VehicleInventory {

    // Adds a new vehicle to the inventory
    public static void addVehicle(ArrayList<Vehicle> vehicles, Scanner input) {
        System.out.print("Enter brand: ");
        String brand = input.nextLine();

        System.out.print("Enter model: ");
        String model = input.nextLine();

        System.out.print("Enter year: ");
        int year = input.nextInt();

        System.out.print("Enter price: ");
        double price = input.nextDouble();
        input.nextLine();

        Vehicle v1 = new Vehicle(brand, model, year, price);
        vehicles.add(v1);

        System.out.println("Vehicle added successfully.");
    }

    // Displays all vehicles in the inventory
    public static void displayAllVehicles(ArrayList<Vehicle> vehicles) {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in inventory.");
            return;
        }

        System.out.println("===== Current Inventory =====");

        for (Vehicle v : vehicles) {
            v.displayInfo();
            System.out.println();
        }
    }

    // Searches for vehicles by brand
    public static void searchByBrand(ArrayList<Vehicle> vehicles, Scanner input) {
        System.out.print("Enter a brand: ");
        String brand = input.nextLine();

        boolean found = false;

        for (Vehicle v : vehicles) {
            if (v.getBrand().equalsIgnoreCase(brand)) {
                v.displayInfo();
                System.out.println();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching vehicles found.");
        }
    }

    // Calculates the average vehicle price
    public static void calculateAveragePrice(ArrayList<Vehicle> vehicles) {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in inventory.");
            return;
        }

        double sum = 0;

        for (Vehicle v : vehicles) {
            sum += v.getPrice();
        }

        double avg = sum / vehicles.size();

        System.out.printf("Average vehicle price: $%,.2f%n", avg);
    }

    // Displays the vehicle with the highest price
    public static void displayMostExpensive(ArrayList<Vehicle> vehicles) {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in inventory.");
            return;
        }

        Vehicle highest = vehicles.get(0);

        for (Vehicle v : vehicles) {
            if (v.getPrice() > highest.getPrice()) {
                highest = v;
            }
        }

        System.out.println("Most expensive vehicle:");
        highest.displayInfo();
    }

    // Main application menu
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Vehicle> vehicles = new ArrayList<>();

        int choice;

        do {
            System.out.println("===== Vehicle Inventory =====");
            System.out.println("1. Add vehicle");
            System.out.println("2. Display all vehicles");
            System.out.println("3. Search by brand");
            System.out.println("4. Calculate average price");
            System.out.println("5. Display most expensive vehicle");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> addVehicle(vehicles, input);

                case 2 -> displayAllVehicles(vehicles);

                case 3 -> searchByBrand(vehicles, input);

                case 4 -> calculateAveragePrice(vehicles);

                case 5 -> displayMostExpensive(vehicles);

                case 6 -> System.out.println(
                    "Exiting Vehicle Inventory. Goodbye!"
                );

                default -> System.out.println("Invalid choice.");
            }

            System.out.println();

        } while (choice != 6);

        input.close();
    }
}
